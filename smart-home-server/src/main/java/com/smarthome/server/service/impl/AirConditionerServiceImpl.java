package com.smarthome.server.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.smarthome.pojo.dto.DeviceControlDTO;
import com.smarthome.pojo.entity.AirConditioner;
import com.smarthome.pojo.vo.DeviceVO;
import com.smarthome.server.mapper.AirConditionerMapper;
import com.smarthome.server.service.AirConditionerService;
import org.springframework.stereotype.Service;

@Service
public class AirConditionerServiceImpl implements AirConditionerService {

    private final AirConditionerMapper airConditionerMapper;

    public AirConditionerServiceImpl(AirConditionerMapper airConditionerMapper) {
        this.airConditionerMapper = airConditionerMapper;
    }

    @Override
    public void controlDevice(DeviceControlDTO dto) {
        // 1. 解析通用指令（cmdType+cmdValue）
        LambdaQueryWrapper<AirConditioner> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AirConditioner::getDeviceId, dto.getDeviceId());
        AirConditioner ac = airConditionerMapper.selectOne(wrapper);
        if (ac == null) return;

        // 2. 根据指令类型更新空调属性
        switch (dto.getCmdType()) {
            case "setTemp":
                ac.setSetTemp(Integer.parseInt(dto.getCmdValue()));
                break;
            case "runMode":
                ac.setRunMode(dto.getCmdValue());
                break;
            case "windSpeed":
                ac.setWindSpeed(dto.getCmdValue());
                break;
            default:
                throw new IllegalArgumentException("不支持的空调指令：" + dto.getCmdType());
        }
        airConditionerMapper.updateById(ac);
    }

    @Override
    public DeviceVO getDeviceDetail(String deviceId) {
        // 1. 查询空调数据
        AirConditioner ac = airConditionerMapper.selectById(deviceId);
        if (ac == null) return null;

        // 2. 封装DeviceVO（仅赋值基础字段+空调专属字段）
        DeviceVO vo = new DeviceVO();
        // 通用字段
        vo.setDeviceId(ac.getDeviceId());
        vo.setDeviceType("ac");
        vo.setDeviceTypeName("空调");
        vo.setDeviceName(ac.getDeviceName());
        vo.setIsOnline(ac.getIsOnline() == 1 ? "在线" : "离线");
        // 空调专属字段（门锁/灯光等字段自动为null，不影响）
        vo.setAcRunMode(ac.getRunMode());
        vo.setAcSetTemp(ac.getSetTemp());
        vo.setAcWindSpeed(ac.getWindSpeed());
        vo.setAcTimingOff(ac.getTimingOff().toString());

        return vo;
    }
}