package com.smarthome.server.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.smarthome.pojo.entity.BraceletHealthData;
import com.smarthome.server.mapper.BraceletHealthDataMapper;
import com.smarthome.server.service.BraceletHealthDataService;
import org.springframework.stereotype.Service;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * 手环健康数据服务实现类
 * 严格匹配BraceletHealthData实体类字段：heartRate、stepCount、bodyTemp等
 */
@Service
public class BraceletHealthDataServiceImpl implements BraceletHealthDataService {

    private final BraceletHealthDataMapper braceletHealthDataMapper;

    public BraceletHealthDataServiceImpl(BraceletHealthDataMapper braceletHealthDataMapper) {
        this.braceletHealthDataMapper = braceletHealthDataMapper;
    }

    @Override
    public BraceletHealthData getLatestByBraceletId(String braceletId) {
        LambdaQueryWrapper<BraceletHealthData> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BraceletHealthData::getBraceletId, braceletId)
                .orderByDesc(BraceletHealthData::getUploadTime) // 按上传时间倒序
                .last("LIMIT 1"); // 取最新一条
        return braceletHealthDataMapper.selectOne(wrapper);
    }

    @Override
    public List<BraceletHealthData> listByTimeRange(String braceletId, Date startTime, Date endTime) {
        LambdaQueryWrapper<BraceletHealthData> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BraceletHealthData::getBraceletId, braceletId)
                .ge(BraceletHealthData::getUploadTime, startTime) // 上传时间>=开始时间
                .le(BraceletHealthData::getUploadTime, endTime)   // 上传时间<=结束时间
                .orderByAsc(BraceletHealthData::getUploadTime);
        return braceletHealthDataMapper.selectList(wrapper);
    }

    @Override
    public List<BraceletHealthData> listTodayData(String braceletId) {
        // 计算今日0点和当前时间
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        Date startTime = calendar.getTime();
        Date endTime = new Date();

        return listByTimeRange(braceletId, startTime, endTime);
    }

    @Override
    public boolean batchSave(List<BraceletHealthData> dataList) {
        for (BraceletHealthData data : dataList) {
            if (data.getUploadTime() == null) {
                data.setUploadTime(new Date());
            }
        }
        // 传入表名（对应实体类的@TableName）
        return braceletHealthDataMapper.insertBatchSomeColumn(dataList, "t_bracelet_health_data") > 0;
    }

    @Override
    public boolean uploadHealthData(BraceletHealthData data) {
        // 自动补全上传时间
        if (data.getUploadTime() == null) {
            data.setUploadTime(new Date());
        }
        // 插入单条数据
        return braceletHealthDataMapper.insert(data) > 0;
    }

    @Override
    public List<BraceletHealthData> getHealthData(String braceletId, Date startTime, Date endTime) {
        // 复用时间范围查询逻辑
        return listByTimeRange(braceletId, startTime, endTime);
    }
}