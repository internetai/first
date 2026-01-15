package com.smarthome.server.service;

import com.smarthome.pojo.dto.DeviceControlDTO;
import com.smarthome.pojo.vo.DeviceVO;

/**
 * 通用设备操作接口：定义所有设备的基础操作规范
 */
public interface DeviceOperationService {
    /**
     * 控制设备（执行具体指令）
     */
    void controlDevice(DeviceControlDTO dto);

    /**
     * 查询设备详情
     */
    DeviceVO getDeviceDetail(String deviceId);
}