package com.smarthome.server.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.smarthome.common.exception.BusinessException;
import com.smarthome.common.utils.JwtUtils;
import com.smarthome.common.utils.PasswordUtils;
import com.smarthome.pojo.dto.RoleAssignDTO;
import com.smarthome.pojo.dto.UserAddDTO;
import com.smarthome.pojo.dto.UserLoginDTO;
import com.smarthome.pojo.entity.User;
import com.smarthome.pojo.entity.UserRole;
import com.smarthome.pojo.vo.UserVO;
import com.smarthome.server.mapper.RoleMapper;
import com.smarthome.server.mapper.UserMapper;
import com.smarthome.server.mapper.UserRoleMapper;
import com.smarthome.server.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {
    @Resource
    private UserMapper userMapper;
    @Resource
    private UserRoleMapper userRoleMapper;
    @Resource
    private RoleMapper roleMapper;
    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    public Map<String, Object> login(UserLoginDTO dto) {
        // 1. 参数校验
        if (!StringUtils.hasText(dto.getPhone()) || !StringUtils.hasText(dto.getPassword())) {
            throw new BusinessException("手机号或密码不能为空");
        }

        // 2. 查询用户
        User user = userMapper.selectOne(
                new LambdaQueryWrapper<User>()
                        .eq(User::getPhone, dto.getPhone())
                        .eq(User::getIsDeleted, 0)
        );
        if (user == null) {
            throw new BusinessException("用户不存在");
        }

        // 3. 校验密码
        if (!PasswordUtils.matches(dto.getPassword(), user.getPassword())) {
            throw new BusinessException("密码错误");
        }

        // 4. 生成JWT令牌
        String token = JwtUtils.generateToken(user.getUserId(),user.getUsername());
        // 5. 缓存令牌（30天过期）
        redisTemplate.opsForValue().set("token:" + user.getUserId(), token, 30, TimeUnit.DAYS);

        // 6. 封装返回结果
        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        result.put("userId", user.getUserId());
        result.put("username", user.getUsername());
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addUser(UserAddDTO dto) {
        // 1. 校验手机号是否已存在
        User existUser = userMapper.selectOne(
                new LambdaQueryWrapper<User>()
                        .eq(User::getPhone, dto.getPhone())
                        .eq(User::getIsDeleted, 0)
        );
        if (existUser != null) {
            throw new BusinessException("手机号已存在");
        }

        // 2. 构建用户实体
        User user = new User();
        user.setUserId(UUID.randomUUID().toString().replace("-", ""));
        user.setUsername(dto.getUsername());
        user.setPhone(dto.getPhone());
        user.setPassword(PasswordUtils.encode(dto.getPassword())); // 密码加密
        user.setAvatar(dto.getAvatar());
        user.setStatus(1); // 正常状态

        // 3. 保存用户
        userMapper.insert(user);

        // 4. 分配默认角色（若有）
        if (StringUtils.hasText(dto.getRoleCode())) {
            UserRole userRole = new UserRole();
            userRole.setUserId(user.getUserId());
            userRole.setRoleCode(dto.getRoleCode());
            userRoleMapper.insert(userRole);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void assignRole(RoleAssignDTO dto) {
        // 1. 校验参数
        if (!StringUtils.hasText(dto.getUserId()) || dto.getRoleCodes() == null || dto.getRoleCodes().isEmpty()) {
            throw new BusinessException("用户ID或角色编码不能为空");
        }

        // 2. 删除原有角色
        userRoleMapper.delete(
                new LambdaQueryWrapper<UserRole>()
                        .eq(UserRole::getUserId, dto.getUserId())
        );

        // 3. 新增角色关联
        List<UserRole> userRoles = dto.getRoleCodes().stream().map(roleCode -> {
            UserRole userRole = new UserRole();
            userRole.setUserId(dto.getUserId());
            userRole.setRoleCode(roleCode);
            return userRole;
        }).collect(Collectors.toList());

        userRoleMapper.insertBatchSomeColumn(userRoles,"t_user_role");
    }

    @Override
    public List<UserVO> listUser() {
        // 1. 查询所有用户
        List<User> userList = userMapper.selectList(
                new LambdaQueryWrapper<User>()
                        .eq(User::getIsDeleted, 0)
        );

        // 2. 转换为VO并补充角色信息
        return userList.stream().map(user -> {
            UserVO vo = new UserVO();
            vo.setUserId(user.getUserId());
            vo.setUsername(user.getUsername());
            vo.setPhone(user.getPhone());
            vo.setAvatar(user.getAvatar());
            vo.setBraceletId(user.getBraceletId());
            vo.setStatus(user.getStatus());

            // 3. 查询用户角色
            List<UserRole> userRoles = userRoleMapper.selectList(
                    new LambdaQueryWrapper<UserRole>()
                            .eq(UserRole::getUserId, user.getUserId())
                            .eq(UserRole::getIsDeleted, 0)
            );
            List<String> roleCodes = userRoles.stream().map(UserRole::getRoleCode).collect(Collectors.toList());
            vo.setRoleCodes(roleCodes);

            // 4. 查询角色名称
            List<String> roleNames = roleCodes.stream().map(roleCode -> {
                return roleMapper.selectOne(
                        new LambdaQueryWrapper<com.smarthome.pojo.entity.Role>()
                                .eq(com.smarthome.pojo.entity.Role::getRoleCode, roleCode)
                ).getRoleName();
            }).collect(Collectors.toList());
            vo.setRoleNames(roleNames);

            return vo;
        }).collect(Collectors.toList());
    }
}