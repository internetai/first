package com.smarthome.server.service.impl;


import com.smarthome.pojo.dto.DeviceControlDTO;
import com.smarthome.pojo.entity.DoorLock;
import com.smarthome.pojo.vo.DeviceVO;
import com.smarthome.server.mapper.DoorLockMapper;
import com.smarthome.server.service.DoorLockService;
import org.springframework.stereotype.Service;

@Service
public class DoorLockServiceImpl implements DoorLockService {

    private final DoorLockMapper doorLockMapper;

    public DoorLockServiceImpl(DoorLockMapper doorLockMapper) {
        this.doorLockMapper = doorLockMapper;
    }

    @Override
    public void controlDevice(DeviceControlDTO dto) {
        DoorLock doorLock = doorLockMapper.selectById(dto.getDeviceId());
        if (doorLock == null) return;

        // 匹配实体类字段名+类型（Integer/String）
        switch (dto.getCmdType()) {
            case "lockStatus":
                doorLock.setLockStatus(Integer.parseInt(dto.getCmdValue()));
                break;
            case "unLockMethod":
                doorLock.setUnlockMethod(dto.getCmdValue());
                break;
            case "isAntiLock":
                doorLock.setIsAntiLock(Integer.parseInt(dto.getCmdValue()));
                break;
            default:
                throw new IllegalArgumentException("不支持的门锁指令：" + dto.getCmdType());
        }

        doorLockMapper.updateById(doorLock);
    }

    @Override
    public DeviceVO getDeviceDetail(String deviceId) {
        DoorLock doorLock = doorLockMapper.selectById(deviceId);
        if (doorLock == null) return null;

        DeviceVO vo = new DeviceVO();
        // 通用字段
        vo.setDeviceId(doorLock.getDeviceId());
        vo.setDeviceType("doorLock");
        vo.setDeviceTypeName("门锁");
        vo.setDeviceName(doorLock.getDeviceName());
        vo.setIsOnline(doorLock.getIsOnline() == 1 ? "在线" : "离线");
        // 匹配实体类字段，适配DeviceVO
        vo.setDoorLockStatus(doorLock.getLockStatus().toString()); // Integer转String
        vo.setDoorLockPwdErrorCount(doorLock.getPwdErrorCount());
        // 扩展字段（可选）
        vo.setDeviceExtInfo("开锁方式：" + doorLock.getUnlockMethod() + "，剩余电量：" + doorLock.getRemainingPower() + "%");

        return vo;
    }
}