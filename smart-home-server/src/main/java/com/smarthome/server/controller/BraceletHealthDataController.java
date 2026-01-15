package com.smarthome.server.controller;

import com.smarthome.pojo.entity.BraceletHealthData;
import com.smarthome.server.service.BraceletHealthDataService;
import org.springframework.web.bind.annotation.*;
import java.util.Date;
import java.util.List;

/**
 * 手环健康数据控制器
 * 路径前缀：/bracelet/health
 * 适配BraceletHealthData实体类所有字段
 */
@RestController
@RequestMapping("/bracelet/health")
public class BraceletHealthDataController {

    private final BraceletHealthDataService braceletHealthDataService;

    public BraceletHealthDataController(BraceletHealthDataService braceletHealthDataService) {
        this.braceletHealthDataService = braceletHealthDataService;
    }

    /**
     * 上传单条健康数据
     */
    @PostMapping("/upload")
    public boolean upload(@RequestBody BraceletHealthData data) {
        return braceletHealthDataService.uploadHealthData(data);
    }

    /**
     * 批量上传健康数据
     */
    @PostMapping("/batch/upload")
    public boolean batchUpload(@RequestBody List<BraceletHealthData> dataList) {
        return braceletHealthDataService.batchSave(dataList);
    }

    /**
     * 获取手环最新健康数据
     */
    @GetMapping("/latest/{braceletId}")
    public BraceletHealthData getLatest(@PathVariable String braceletId) {
        return braceletHealthDataService.getLatestByBraceletId(braceletId);
    }

    /**
     * 获取今日健康数据
     */
    @GetMapping("/today/{braceletId}")
    public List<BraceletHealthData> getTodayData(@PathVariable String braceletId) {
        return braceletHealthDataService.listTodayData(braceletId);
    }

    /**
     * 按时间范围查询健康数据
     */
    @GetMapping("/list")
    public List<BraceletHealthData> getHealthData(
            @RequestParam String braceletId,
            @RequestParam Date startTime,
            @RequestParam Date endTime) {
        return braceletHealthDataService.getHealthData(braceletId, startTime, endTime);
    }
}