package com.smarthome.server.service;

import com.smarthome.pojo.dto.DeviceControlDTO;
import com.smarthome.pojo.vo.DeviceVO;

import java.util.List;

/**
 * 设备总管理器：统一调度所有设备的操作
 */
public interface DeviceManagerService {
    /**
     * 统一控制设备（路由到具体设备Service）
     */
    void controlDevice(DeviceControlDTO dto);

    /**
     * 查询所有设备列表
     */
    List<DeviceVO> listDevice();

    /**
     * 查询单台设备详情
     */
    DeviceVO getDeviceDetail(String deviceId);
}