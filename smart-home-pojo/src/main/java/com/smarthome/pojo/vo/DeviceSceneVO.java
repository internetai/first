package com.smarthome.pojo.vo;

import lombok.Data;

/**
 * 设备场景VO
 * 用于封装场景相关的展示/传输数据
 */
@Data // 核心：自动生成getter/setter/toString/equals/hashCode，解决方法无法解析问题
public class DeviceSceneVO {
    /**
     * 场景名称（如：起床场景、睡眠场景、离家场景）
     */
    private String sceneName;

    /**
     * 场景类型（如：wakeUp、sleep、leaveHome）
     * 对应SceneService中的场景标识，解决setSceneType/getSceneType缺失问题
     */
    private String sceneType;

    /**
     * 扩展字段（可选，根据业务需求添加）
     */
    // 场景描述（如：起床后自动开启灯光和窗帘）
    private String sceneDesc;
    // 关联设备ID（多个用逗号分隔，如：light_001,curtain_001）
    private String deviceIds;
}