package com.smarthome.server.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.smarthome.common.exception.BusinessException;
import com.smarthome.pojo.entity.Role;
import com.smarthome.pojo.entity.RolePermission;
import com.smarthome.pojo.vo.RoleVO;
import com.smarthome.server.mapper.PermissionMapper;
import com.smarthome.server.mapper.RoleMapper;
import com.smarthome.server.mapper.RolePermissionMapper;
import com.smarthome.server.service.RoleService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoleServiceImpl implements RoleService {
    @Resource
    private RoleMapper roleMapper;
    @Resource
    private RolePermissionMapper rolePermissionMapper;
    @Resource
    private PermissionMapper permissionMapper;

    @Override
    public void createRole(Role role) {
        // 1. 校验参数
        if (!StringUtils.hasText(role.getRoleCode()) || !StringUtils.hasText(role.getRoleName())) {
            throw new BusinessException("角色编码或名称不能为空");
        }

        // 2. 校验角色编码是否已存在
        Role existRole = roleMapper.selectOne(
                new LambdaQueryWrapper<Role>()
                        .eq(Role::getRoleCode, role.getRoleCode())
                        .eq(Role::getIsDeleted, 0)
        );
        if (existRole != null) {
            throw new BusinessException("角色编码已存在");
        }

        // 3. 保存角色
        roleMapper.insert(role);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void assignPermission(String roleCode, List<String> permCodes) {
        // 1. 校验参数
        if (!StringUtils.hasText(roleCode) || permCodes == null || permCodes.isEmpty()) {
            throw new BusinessException("角色编码或权限编码不能为空");
        }

        // 2. 删除原有权限
        rolePermissionMapper.delete(
                new LambdaQueryWrapper<RolePermission>()
                        .eq(RolePermission::getRoleCode, roleCode)
        );

        // 3. 新增权限关联
        List<RolePermission> rolePermissions = permCodes.stream().map(permCode -> {
            RolePermission rp = new RolePermission();
            rp.setRoleCode(roleCode);
            rp.setPermCode(permCode);
            return rp;
        }).collect(Collectors.toList());

        rolePermissionMapper.insertBatchSomeColumn(rolePermissions, "t_role_permission");
    }

    @Override
    public List<RoleVO> listRole() {
        // 1. 查询所有角色
        List<Role> roleList = roleMapper.selectList(
                new LambdaQueryWrapper<Role>()
                        .eq(Role::getIsDeleted, 0)
        );

        // 2. 转换为VO并补充权限信息
        return roleList.stream().map(role -> {
            RoleVO vo = new RoleVO();
            vo.setRoleCode(role.getRoleCode());
            vo.setRoleName(role.getRoleName());
            vo.setDescription(role.getDescription());

            // 3. 查询角色权限
            List<RolePermission> rolePermissions = rolePermissionMapper.selectList(
                    new LambdaQueryWrapper<RolePermission>()
                            .eq(RolePermission::getRoleCode, role.getRoleCode())
                            .eq(RolePermission::getIsDeleted, 0)
            );
            List<String> permCodes = rolePermissions.stream().map(RolePermission::getPermCode).collect(Collectors.toList());
            vo.setPermCodes(permCodes);

            // 4. 查询权限名称
            List<String> permNames = permCodes.stream().map(permCode -> {
                return permissionMapper.selectOne(
                        new LambdaQueryWrapper<com.smarthome.pojo.entity.Permission>()
                                .eq(com.smarthome.pojo.entity.Permission::getPermCode, permCode)
                ).getPermName();
            }).collect(Collectors.toList());
            vo.setPermNames(permNames);

            return vo;
        }).collect(Collectors.toList());
    }
}