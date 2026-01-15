package com.smarthome.server.service.impl;


import com.smarthome.pojo.dto.DeviceControlDTO;
import com.smarthome.pojo.entity.Refrigerator;
import com.smarthome.pojo.vo.DeviceVO;
import com.smarthome.server.mapper.RefrigeratorMapper;
import com.smarthome.server.service.RefrigeratorService;
import org.springframework.stereotype.Service;

@Service
public class RefrigeratorServiceImpl implements RefrigeratorService {

    private final RefrigeratorMapper refrigeratorMapper;

    public RefrigeratorServiceImpl(RefrigeratorMapper refrigeratorMapper) {
        this.refrigeratorMapper = refrigeratorMapper;
    }

    @Override
    public void controlDevice(DeviceControlDTO dto) {
        Refrigerator fridge = refrigeratorMapper.selectById(dto.getDeviceId());
        if (fridge == null) return;

        // 匹配实体类字段名（如coldStorageTemp）+ 类型（Integer）
        switch (dto.getCmdType()) {
            case "powerStatus":
                fridge.setPowerStatus(Integer.parseInt(dto.getCmdValue()));
                break;
            case "coldStorageTemp":
                fridge.setColdStorageTemp(Integer.parseInt(dto.getCmdValue()));
                break;
            case "freezerTemp":
                fridge.setFreezerTemp(Integer.parseInt(dto.getCmdValue()));
                break;
            case "freshKeepingTemp":
                fridge.setFreshKeepingTemp(Integer.parseInt(dto.getCmdValue()));
                break;
            case "energySavingMode":
                fridge.setEnergySavingMode(Integer.parseInt(dto.getCmdValue())); // 匹配Integer类型
                break;
            default:
                throw new IllegalArgumentException("不支持的冰箱指令：" + dto.getCmdType());
        }

        refrigeratorMapper.updateById(fridge);
    }

    @Override
    public DeviceVO getDeviceDetail(String deviceId) {
        Refrigerator fridge = refrigeratorMapper.selectById(deviceId);
        if (fridge == null) return null;

        DeviceVO vo = new DeviceVO();
        // 通用字段
        vo.setDeviceId(fridge.getDeviceId());
        vo.setDeviceType("refrigerator");
        vo.setDeviceTypeName("冰箱");
        vo.setDeviceName(fridge.getDeviceName());
        vo.setIsOnline(fridge.getIsOnline() == 1 ? "在线" : "离线");
        // 匹配实体类字段名，同时适配DeviceVO字段（转为String/Integer）
        vo.setFridgeColdTemp(fridge.getColdStorageTemp()); // 对应VO的fridgeColdTemp
        vo.setFridgeFreezeTemp(fridge.getFreezerTemp());   // 对应VO的fridgeFreezeTemp
        // 节能模式：Integer转String（匹配VO的String类型）
        vo.setFridgeEnergySavingMode(fridge.getEnergySavingMode().toString());

        return vo;
    }
}