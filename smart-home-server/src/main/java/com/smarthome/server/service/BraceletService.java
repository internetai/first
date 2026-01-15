package com.smarthome.server.service;

import com.smarthome.pojo.entity.Bracelet;
import java.util.List;

/**
 * 手环基础管理服务接口
 * 适配Bracelet实体类字段：braceletId、userId、battery等
 */
public interface BraceletService {
    /**
     * 新增手环
     * @param bracelet 手环基础信息
     * @return 新增后的手环（含生成的braceletId）
     */
    Bracelet saveBracelet(Bracelet bracelet);

    /**
     * 根据手环ID（braceletId）查询手环信息
     * @param braceletId 手环唯一标识（非主键id）
     * @return 手环详情
     */
    Bracelet getBraceletByBraceletId(String braceletId);

    /**
     * 查询用户绑定的所有手环
     * @param userId 用户ID
     * @return 手环列表
     */
    List<Bracelet> listBraceletByUserId(String userId);

    /**
     * 绑定手环到指定用户
     * @param braceletId 手环唯一标识
     * @param userId 用户ID
     * @return 是否绑定成功
     */
    boolean bindUser(String braceletId, String userId);

    /**
     * 更新手环在线状态
     * @param braceletId 手环唯一标识
     * @param isOnline 在线状态（1=在线，0=离线）
     * @return 是否更新成功
     */
    boolean updateOnlineStatus(String braceletId, Integer isOnline);

    /**
     * 更新手环电量
     * @param braceletId 手环唯一标识
     * @param battery 电量（%）
     * @return 是否更新成功
     */
    boolean updateBattery(String braceletId, Integer battery);
}