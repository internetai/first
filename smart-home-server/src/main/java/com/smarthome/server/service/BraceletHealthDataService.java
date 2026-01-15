package com.smarthome.server.service;

import com.smarthome.pojo.entity.BraceletHealthData;
import java.util.Date;
import java.util.List;

/**
 * 手环健康数据服务接口
 * 适配BraceletHealthData实体类字段：heartRate、stepCount、bodyTemp等
 */
public interface BraceletHealthDataService {
    /**
     * 根据手环ID查询最新健康数据
     * @param braceletId 手环唯一标识
     * @return 最新健康数据
     */
    BraceletHealthData getLatestByBraceletId(String braceletId);

    /**
     * 按时间范围查询手环健康数据
     * @param braceletId 手环唯一标识
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 健康数据列表
     */
    List<BraceletHealthData> listByTimeRange(String braceletId, Date startTime, Date endTime);

    /**
     * 查询手环今日健康数据
     * @param braceletId 手环唯一标识
     * @return 今日健康数据列表
     */
    List<BraceletHealthData> listTodayData(String braceletId);

    /**
     * 批量保存手环健康数据
     * @param dataList 健康数据列表
     * @return 是否保存成功
     */
    boolean batchSave(List<BraceletHealthData> dataList);

    /**
     * 上传单条手环健康数据
     * @param data 单条健康数据
     * @return 是否上传成功
     */
    boolean uploadHealthData(BraceletHealthData data);

    /**
     * 适配Controller调用：按时间范围查询
     * @param braceletId 手环唯一标识
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 健康数据列表
     */
    List<BraceletHealthData> getHealthData(String braceletId, Date startTime, Date endTime);
}