package com.smarthome.server.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.exceptions.MybatisPlusException;
import com.smarthome.pojo.dto.DevicePermissionDTO;
import com.smarthome.pojo.entity.DevicePermission;
import com.smarthome.server.mapper.DevicePermissionMapper;
import com.smarthome.server.service.DevicePermissionService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;

/**
 * 设备权限业务实现类
 * 核心：通过Mapper层操作数据库，完成权限的增/查/改
 */
@Service
public class DevicePermissionServiceImpl implements DevicePermissionService {

    // 注入Mapper（数据库操作核心）
    @Resource
    private DevicePermissionMapper permissionMapper;

    /**
     * 为用户分配设备权限（核心：新增数据到数据库）
     */
    @Override
    public boolean assignDevicePermission(DevicePermissionDTO permissionDTO) {
        // 1. 入参校验（避免空值入库）
        if (!checkPermissionDTO(permissionDTO)) {
            throw new IllegalArgumentException("权限参数不完整！用户ID/设备ID/权限类型不能为空");
        }

        // 2. 校验是否已存在该权限（避免重复分配）
        LambdaQueryWrapper<DevicePermission> checkWrapper = new LambdaQueryWrapper<>();
        checkWrapper.eq(DevicePermission::getUserId, permissionDTO.getUserId())
                .eq(DevicePermission::getDeviceId, permissionDTO.getDeviceId());
        DevicePermission existPermission = permissionMapper.selectOne(checkWrapper);
        if (existPermission != null) {
            throw new MybatisPlusException("用户[" + permissionDTO.getUserId() + "]已拥有设备[" + permissionDTO.getDeviceId() + "]的权限，无需重复分配");
        }

        // 3. DTO转Entity（DTO用于传输，Entity用于数据库映射）
        DevicePermission permission = new DevicePermission();
        BeanUtils.copyProperties(permissionDTO, permission);

        // 4. 补充默认值（如权限状态默认启用）
        if (!StringUtils.hasText(permission.getPermissionStatus())) {
            permission.setPermissionStatus("enable"); // enable-启用，disable-禁用
        }

        // 5. 调用Mapper插入数据库
        try {
            int insertCount = permissionMapper.insert(permission);
            return insertCount > 0; // 插入成功返回true，失败返回false
        } catch (Exception e) {
            throw new MybatisPlusException("分配权限失败：" + e.getMessage());
        }
    }

    /**
     * 查询用户对指定设备的权限（核心：从数据库查询数据）
     */
    @Override
    public DevicePermissionDTO queryDevicePermission(String userId, String deviceId) {
        // 1. 入参校验
        if (!StringUtils.hasText(userId) || !StringUtils.hasText(deviceId)) {
            throw new IllegalArgumentException("用户ID和设备ID不能为空");
        }

        // 2. 构建查询条件（LambdaQueryWrapper避免硬编码字段名）
        LambdaQueryWrapper<DevicePermission> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(DevicePermission::getUserId, userId)
                .eq(DevicePermission::getDeviceId, deviceId);

        // 3. 调用Mapper查询
        DevicePermission permission = permissionMapper.selectOne(queryWrapper);
        if (permission == null) {
            return null; // 无权限返回null，也可返回空DTO
        }

        // 4. Entity转DTO返回（对外暴露DTO，隐藏Entity字段）
        DevicePermissionDTO dto = new DevicePermissionDTO();
        BeanUtils.copyProperties(permission, dto);
        return dto;
    }

    /**
     * 修改设备权限状态（启用/禁用）（核心：更新数据库数据）
     */
    @Override
    public boolean updatePermissionStatus(DevicePermissionDTO permissionDTO) {
        // 1. 入参校验
        if (!checkPermissionDTO(permissionDTO) || !StringUtils.hasText(permissionDTO.getPermissionStatus())) {
            throw new IllegalArgumentException("权限参数不完整！必须包含用户ID/设备ID/权限状态");
        }

        // 2. 校验权限状态合法性
        if (!"enable".equals(permissionDTO.getPermissionStatus()) && !"disable".equals(permissionDTO.getPermissionStatus())) {
            throw new IllegalArgumentException("权限状态只能是enable（启用）或disable（禁用）");
        }

        // 3. 构建更新实体（只更新需要修改的字段：permissionStatus）
        DevicePermission updateEntity = new DevicePermission();
        updateEntity.setPermissionStatus(permissionDTO.getPermissionStatus());

        // 4. 构建更新条件（根据用户ID+设备ID定位数据）
        LambdaQueryWrapper<DevicePermission> updateWrapper = new LambdaQueryWrapper<>();
        updateWrapper.eq(DevicePermission::getUserId, permissionDTO.getUserId())
                .eq(DevicePermission::getDeviceId, permissionDTO.getDeviceId());

        // 5. 调用Mapper更新数据库
        try {
            int updateCount = permissionMapper.update(updateEntity, updateWrapper);
            return updateCount > 0;
        } catch (Exception e) {
            throw new MybatisPlusException("修改权限状态失败：" + e.getMessage());
        }
    }

    /**
     * 私有工具方法：校验DTO核心参数是否完整
     */
    private boolean checkPermissionDTO(DevicePermissionDTO dto) {
        return dto != null
                && StringUtils.hasText(dto.getUserId())
                && StringUtils.hasText(dto.getDeviceId())
                && StringUtils.hasText(dto.getPermissionType());
    }
}