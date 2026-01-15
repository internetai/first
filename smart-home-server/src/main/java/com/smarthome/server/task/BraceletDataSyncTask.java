package com.smarthome.server.task;

import com.smarthome.pojo.entity.Bracelet;
import com.smarthome.pojo.entity.BraceletHealthData;
import com.smarthome.server.mapper.BraceletHealthDataMapper;
import com.smarthome.server.mapper.BraceletMapper;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;
import java.util.Random;

/**
 * 手环数据同步任务：模拟手环定时上报健康数据（实际场景可对接硬件接口）
 */
@Component
public class BraceletDataSyncTask {
    private static final Logger log = LoggerFactory.getLogger(BraceletDataSyncTask.class);
    @Resource
    private BraceletMapper braceletMapper;
    @Resource
    private BraceletHealthDataMapper healthDataMapper;
    private final Random random = new Random();

    // 每5分钟执行一次（模拟手环数据上报）
    @Scheduled(cron = "0 0/5 * * * ?")
    public void syncBraceletData() {
        log.info("开始执行手环数据同步任务");

        // 1. 查询所有已绑定的手环
        List<Bracelet> braceletList = braceletMapper.selectList(
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<Bracelet>()
                        .eq(Bracelet::getIsDeleted, 0)
                        .eq(Bracelet::getIsOnline, 1)
        );

        // 2. 模拟生成健康数据并保存
        for (Bracelet bracelet : braceletList) {
            BraceletHealthData data = new BraceletHealthData();
            data.setBraceletId(bracelet.getBraceletId());
            data.setHeartRate(60 + random.nextInt(30)); // 心率：60-90
            data.setStepCount(1000 + random.nextInt(5000)); // 步数：1000-6000
            data.setSleepTime(300 + random.nextInt(300)); // 睡眠：300-600分钟
            data.setBodyTemp(36.5 + random.nextDouble()); // 体温：36.5-37.5℃
            data.setUploadTime(new Date());

            healthDataMapper.insert(data);
            log.info("手环[{}]数据同步完成", bracelet.getBraceletId());
        }

        log.info("手环数据同步任务执行完成，共同步{}台手环数据", braceletList.size());
    }
}