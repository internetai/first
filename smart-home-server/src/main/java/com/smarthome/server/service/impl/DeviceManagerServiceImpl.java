package com.smarthome.server.service.impl;

import com.smarthome.common.exception.BusinessException;
import com.smarthome.pojo.dto.DeviceControlDTO;
import com.smarthome.pojo.entity.BaseDevice;
import com.smarthome.pojo.vo.DeviceVO;
import com.smarthome.server.factory.DeviceFactory;
import com.smarthome.server.mapper.BaseDeviceMapper;
import com.smarthome.server.service.DeviceManagerService;
import com.smarthome.server.service.DeviceOperationService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 设备管理服务实现类
 * 修复点：移除LambdaQueryWrapper中错误的query()调用，改用标准构造方式
 */
@Service
public class DeviceManagerServiceImpl implements DeviceManagerService {
    @Resource
    private BaseDeviceMapper baseDeviceMapper;
    @Resource
    private DeviceFactory deviceFactory;

    @Override
    public void controlDevice(DeviceControlDTO dto) {
        // 1. 获取设备类型对应的Service
        DeviceOperationService deviceService = deviceFactory.getDeviceService(dto.getDeviceType());
        // 2. 执行具体设备控制
        deviceService.controlDevice(dto);
    }

    @Override
    public List<DeviceVO> listDevice() {
        // 修复点1：LambdaQueryWrapper标准构造方式（移除query()）
        LambdaQueryWrapper<BaseDevice> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BaseDevice::getIsDeleted, 0);

        // 查询所有未删除的基础设备
        List<BaseDevice> deviceList = baseDeviceMapper.selectList(wrapper);

        // 转换为VO并补充设备详情
        return deviceList.stream().map(device -> {
            DeviceVO vo = new DeviceVO();
            vo.setDeviceId(device.getDeviceId());
            vo.setDeviceType(device.getDeviceType());
            vo.setDeviceName(device.getDeviceName());
            vo.setIsOnline(device.getIsOnline() == 1 ? "在线" : "离线");

            // 补充具体设备属性
            DeviceOperationService deviceService = deviceFactory.getDeviceService(device.getDeviceType());
            DeviceVO detail = deviceService.getDeviceDetail(device.getDeviceId());
            if (detail != null) {
                // 合并基础信息和专属属性
                vo.setAcRunMode(detail.getAcRunMode());
                vo.setCurtainOpenPercent(detail.getCurtainOpenPercent());
                vo.setLightBrightness(detail.getLightBrightness());
                // 其他设备属性（可按需扩展）
                vo.setDoorLockStatus(detail.getDoorLockStatus());
                vo.setFridgeColdTemp(detail.getFridgeColdTemp());
            }
            return vo;
        }).collect(Collectors.toList());
    }

    @Override
    public DeviceVO getDeviceDetail(String deviceId) {
        // 修复点2：LambdaQueryWrapper标准构造方式（移除query()）
        LambdaQueryWrapper<BaseDevice> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BaseDevice::getDeviceId, deviceId)
                .eq(BaseDevice::getIsDeleted, 0);

        // 查询基础设备信息
        BaseDevice baseDevice = baseDeviceMapper.selectOne(wrapper);
        if (baseDevice == null) {
            throw new BusinessException("设备不存在");
        }

        // 获取具体设备详情
        DeviceOperationService deviceService = deviceFactory.getDeviceService(baseDevice.getDeviceType());
        DeviceVO detail = deviceService.getDeviceDetail(deviceId);

        // 填充基础信息
        detail.setDeviceId(baseDevice.getDeviceId());
        detail.setDeviceType(baseDevice.getDeviceType());
        detail.setDeviceName(baseDevice.getDeviceName());
        detail.setIsOnline(baseDevice.getIsOnline() == 1 ? "在线" : "离线");

        return detail;
    }
}