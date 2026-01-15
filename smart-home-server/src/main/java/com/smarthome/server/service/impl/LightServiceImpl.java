package com.smarthome.server.service.impl;


import com.smarthome.pojo.dto.DeviceControlDTO;
import com.smarthome.pojo.entity.Light;
import com.smarthome.pojo.vo.DeviceVO;
import com.smarthome.server.mapper.LightMapper;
import com.smarthome.server.service.LightService;
import org.springframework.stereotype.Service;

@Service
public class LightServiceImpl implements LightService {

    private final LightMapper lightMapper;

    public LightServiceImpl(LightMapper lightMapper) {
        this.lightMapper = lightMapper;
    }

    @Override
    public void controlDevice(DeviceControlDTO dto) {
        Light light = lightMapper.selectById(dto.getDeviceId());
        if (light == null) return;

        // 匹配实体类字段名+类型（Integer/String）
        switch (dto.getCmdType()) {
            case "lightStatus":
                light.setLightStatus(Integer.parseInt(dto.getCmdValue()));
                break;
            case "brightness":
                light.setBrightness(Integer.parseInt(dto.getCmdValue()));
                break;
            case "colorTemperature":
                light.setColorTemperature(Integer.parseInt(dto.getCmdValue()));
                break;
            case "lightMode":
                light.setLightMode(dto.getCmdValue());
                break;
            case "isAutoAdjust":
                light.setIsAutoAdjust(Integer.parseInt(dto.getCmdValue()));
                break;
            default:
                throw new IllegalArgumentException("不支持的灯光指令：" + dto.getCmdType());
        }

        lightMapper.updateById(light);
    }

    @Override
    public DeviceVO getDeviceDetail(String deviceId) {
        Light light = lightMapper.selectById(deviceId);
        if (light == null) return null;

        DeviceVO vo = new DeviceVO();
        // 通用字段
        vo.setDeviceId(light.getDeviceId());
        vo.setDeviceType("light");
        vo.setDeviceTypeName("灯光");
        vo.setDeviceName(light.getDeviceName());
        vo.setIsOnline(light.getIsOnline() == 1 ? "在线" : "离线");
        // 匹配实体类字段，适配DeviceVO
        vo.setLightSwitchStatus(light.getLightStatus() == 1 ? "开" : "关");
        vo.setLightBrightness(light.getBrightness());
        vo.setLightColorTemp(light.getColorTemperature() + "K"); // 补充色温单位
        // 扩展信息
        vo.setDeviceExtInfo("灯光模式：" + light.getLightMode() + "，自动调光：" + (light.getIsAutoAdjust() == 1 ? "开启" : "关闭"));

        return vo;
    }
}