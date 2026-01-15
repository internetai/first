package com.smarthome.server.service;

import com.smarthome.pojo.vo.DeviceSceneVO;
import java.util.List;

/**
 * 场景服务接口：补充缺失的方法
 */
public interface SceneService {
    // 1. 新增场景（对应createScene）
    DeviceSceneVO createScene(DeviceSceneVO sceneVO);

    // 2. 触发场景（对应triggerScene）
    void triggerScene(String sceneId);

    // 3. 列表查询场景（对应listScene）
    List<DeviceSceneVO> listScene();

    // 原有方法：执行场景
    void executeScene(String sceneType);
}