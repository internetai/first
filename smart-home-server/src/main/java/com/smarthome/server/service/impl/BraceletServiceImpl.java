package com.smarthome.server.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.smarthome.pojo.entity.Bracelet;
import com.smarthome.server.mapper.BraceletMapper;
import com.smarthome.server.service.BraceletService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

/**
 * 手环基础管理服务实现类
 * 严格匹配Bracelet实体类字段和MyBatis-Plus注解
 */
@Service
public class BraceletServiceImpl implements BraceletService {

    private final BraceletMapper braceletMapper;

    // 构造器注入Mapper
    public BraceletServiceImpl(BraceletMapper braceletMapper) {
        this.braceletMapper = braceletMapper;
    }

    @Override
    public Bracelet saveBracelet(Bracelet bracelet) {
        // 生成唯一braceletId（非主键id）
        if (bracelet.getBraceletId() == null || bracelet.getBraceletId().isEmpty()) {
            bracelet.setBraceletId("BR" + UUID.randomUUID().toString().replace("-", "").substring(0, 10));
        }
        // 默认值设置
        if (bracelet.getIsOnline() == null) {
            bracelet.setIsOnline(0); // 默认离线
        }
        if (bracelet.getBattery() == null) {
            bracelet.setBattery(100); // 默认满电
        }
        braceletMapper.insert(bracelet);
        return bracelet;
    }

    @Override
    public Bracelet getBraceletByBraceletId(String braceletId) {
        LambdaQueryWrapper<Bracelet> wrapper = new LambdaQueryWrapper<>();
        // 匹配实体类字段：braceletId（对应数据库bracelet_id）
        wrapper.eq(Bracelet::getBraceletId, braceletId)
                .eq(Bracelet::getIsDeleted, 0); // 未删除
        return braceletMapper.selectOne(wrapper);
    }

    @Override
    public List<Bracelet> listBraceletByUserId(String userId) {
        LambdaQueryWrapper<Bracelet> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Bracelet::getUserId, userId)
                .eq(Bracelet::getIsDeleted, 0);
        return braceletMapper.selectList(wrapper);
    }

    @Override
    public boolean bindUser(String braceletId, String userId) {
        LambdaUpdateWrapper<Bracelet> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(Bracelet::getBraceletId, braceletId)
                .eq(Bracelet::getIsDeleted, 0)
                .set(Bracelet::getUserId, userId)
                .set(Bracelet::getUpdateTime, new java.util.Date()); // 更新时间
        return braceletMapper.update(null, wrapper) > 0;
    }

    @Override
    public boolean updateOnlineStatus(String braceletId, Integer isOnline) {
        LambdaUpdateWrapper<Bracelet> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(Bracelet::getBraceletId, braceletId)
                .eq(Bracelet::getIsDeleted, 0)
                .set(Bracelet::getIsOnline, isOnline)
                .set(Bracelet::getUpdateTime, new java.util.Date());
        return braceletMapper.update(null, wrapper) > 0;
    }

    @Override
    public boolean updateBattery(String braceletId, Integer battery) {
        LambdaUpdateWrapper<Bracelet> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(Bracelet::getBraceletId, braceletId)
                .eq(Bracelet::getIsDeleted, 0)
                .set(Bracelet::getBattery, battery)
                .set(Bracelet::getUpdateTime, new java.util.Date());
        return braceletMapper.update(null, wrapper) > 0;
    }
}