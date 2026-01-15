package com.smarthome.server.service.impl;

import com.smarthome.pojo.vo.DeviceSceneVO;
import com.smarthome.server.service.SceneService;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

/**
 * 场景服务实现类：实现新增的方法
 */
@Service
public class SceneServiceImpl implements SceneService {

    // 模拟数据库存储场景
    private final List<DeviceSceneVO> sceneList = new ArrayList<>();

    @Override
    public DeviceSceneVO createScene(DeviceSceneVO sceneVO) {
        // 实际业务：保存到数据库
        sceneList.add(sceneVO);
        return sceneVO;
    }

    @Override
    public void triggerScene(String sceneId) {
        // 实际业务：根据sceneId查询场景并执行
        System.out.println("触发场景，ID：" + sceneId);
    }

    @Override
    public List<DeviceSceneVO> listScene() {
        // 实际业务：从数据库查询列表
        return sceneList;
    }

    // 原有方法：执行场景
    @Override
    public void executeScene(String sceneType) {
        switch (sceneType) {
            case "wakeUp":
                executeWakeUpScene();
                break;
            case "sleep":
                executeSleepScene();
                break;
            default:
                throw new IllegalArgumentException("不支持的场景类型");
        }
    }

    // 原有场景逻辑
    private void executeWakeUpScene() {
        System.out.println("执行起床场景");
    }

    private void executeSleepScene() {
        System.out.println("执行睡眠场景");
    }
}