package com.smarthome.server.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.smarthome.common.exception.BusinessException;
import com.smarthome.pojo.entity.Permission;
import com.smarthome.server.mapper.PermissionMapper;
import com.smarthome.server.service.PermissionService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class PermissionServiceImpl implements PermissionService {
    @Resource
    private PermissionMapper permissionMapper;

    @Override
    public void createPermission(Permission permission) {
        // 1. 校验参数
        if (!StringUtils.hasText(permission.getPermCode()) || !StringUtils.hasText(permission.getPermName())) {
            throw new BusinessException("权限编码或名称不能为空");
        }

        // 2. 校验权限编码是否已存在
        Permission existPerm = permissionMapper.selectOne(
                new LambdaQueryWrapper<Permission>()
                        .eq(Permission::getPermCode, permission.getPermCode())
                        .eq(Permission::getIsDeleted, 0)
        );
        if (existPerm != null) {
            throw new BusinessException("权限编码已存在");
        }

        // 3. 保存权限
        permissionMapper.insert(permission);
    }
}