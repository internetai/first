package com.smarthome.server.task;

import com.smarthome.pojo.entity.BaseDevice;
import com.smarthome.server.mapper.BaseDeviceMapper;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Random;

/**
 * 设备在线状态检测任务：定时检测设备是否在线，更新设备状态
 */
@Component
public class DeviceStatusCheckTask {
    private static final Logger log = LoggerFactory.getLogger(DeviceStatusCheckTask.class);
    @Resource
    private BaseDeviceMapper baseDeviceMapper;
    private final Random random = new Random();

    // 每1分钟执行一次（检测设备在线状态）
    @Scheduled(cron = "0 */1 * * * ?")
    public void checkDeviceStatus() {
        log.info("开始执行设备在线状态检测任务");

        // 1. 查询所有设备
        List<BaseDevice> deviceList = baseDeviceMapper.selectList(
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<BaseDevice>()
                        .eq(BaseDevice::getIsDeleted, 0)
        );

        // 2. 模拟检测设备在线状态（实际场景可对接硬件网关）
        for (BaseDevice device : deviceList) {
            int isOnline = random.nextInt(10) > 1 ? 1 : 0; // 模拟90%在线率
            device.setIsOnline(isOnline);
            baseDeviceMapper.updateById(device);
            log.info("设备[{}]当前状态：{}", device.getDeviceId(), isOnline == 1 ? "在线" : "离线");
        }

        log.info("设备在线状态检测任务执行完成，共检测{}台设备", deviceList.size());
    }
}