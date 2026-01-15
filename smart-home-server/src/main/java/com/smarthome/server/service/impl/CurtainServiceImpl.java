package com.smarthome.server.service.impl;


import com.smarthome.pojo.dto.DeviceControlDTO;
import com.smarthome.pojo.entity.Curtain;
import com.smarthome.pojo.vo.DeviceVO;
import com.smarthome.server.mapper.CurtainMapper;
import com.smarthome.server.service.CurtainService;
import org.springframework.stereotype.Service;

@Service
public class CurtainServiceImpl implements CurtainService {

    private final CurtainMapper curtainMapper;

    // 构造器注入（避免字段注入警告）
    public CurtainServiceImpl(CurtainMapper curtainMapper) {
        this.curtainMapper = curtainMapper;
    }

    @Override
    public void controlDevice(DeviceControlDTO dto) {
        // 1. 查询窗帘设备
        Curtain curtain = curtainMapper.selectById(dto.getDeviceId());
        if (curtain == null) return;

        // 2. 解析窗帘指令（cmdType+cmdValue）
        if ("openPercent".equals(dto.getCmdType())) {
            curtain.setOpenPercent(dto.getCmdValue());
        } else if ("autoMode".equals(dto.getCmdType())) {
            curtain.setAutoMode(dto.getCmdValue());
        } else {
            throw new IllegalArgumentException("不支持的窗帘指令：" + dto.getCmdType());
        }

        // 3. 更新设备
        curtainMapper.updateById(curtain);
    }

    @Override
    public DeviceVO getDeviceDetail(String deviceId) {
        // 1. 查询窗帘数据
        Curtain curtain = curtainMapper.selectById(deviceId);
        if (curtain == null) return null;

        // 2. 封装DeviceVO（仅赋值基础+窗帘专属字段）
        DeviceVO vo = new DeviceVO();
        // 通用字段
        vo.setDeviceId(curtain.getDeviceId());
        vo.setDeviceType("curtain");
        vo.setDeviceTypeName("窗帘");
        vo.setDeviceName(curtain.getDeviceName());
        vo.setIsOnline(curtain.getIsOnline() == 1 ? "在线" : "离线");
        // 窗帘专属字段
        vo.setCurtainOpenPercent(curtain.getOpenPercent());
        vo.setCurtainAutoMode(curtain.getAutoMode());

        return vo;
    }
}