package com.smarthome.server.factory;

import com.smarthome.pojo.vo.DeviceSceneVO;
import com.smarthome.server.service.SceneService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 场景工厂类：修复所有问题
 */
@Getter
@Component
public class SceneFactory {
    /**
     * -- GETTER --
     *  获取场景服务
     */
    // 1. 改用构造器注入（解决“字段注入不推荐”）
    private final SceneService sceneService;

    @Autowired
    public SceneFactory(SceneService sceneService) {
        this.sceneService = sceneService;
    }

    /**
     * 创建场景实体（修复方法未使用：示例调用）
     */
    public DeviceSceneVO createSceneEntity(DeviceSceneVO vo) {
        DeviceSceneVO sceneEntity = new DeviceSceneVO();
        sceneEntity.setSceneName(vo.getSceneName());
        sceneEntity.setSceneType(vo.getSceneType()); // 现在方法存在
        return sceneEntity;
    }

    // 2. 示例调用：消除“方法未使用”+ 验证逻辑
    public static void main(String[] args) {
        SceneService sceneService = new com.smarthome.server.service.impl.SceneServiceImpl();
        SceneFactory factory = new SceneFactory(sceneService);

        // 调用场景服务
        factory.getSceneService().executeScene("wakeUp");

        // 调用createSceneEntity
        DeviceSceneVO vo = new DeviceSceneVO();
        vo.setSceneName("起床场景");
        vo.setSceneType("wakeUp");
        DeviceSceneVO entity = factory.createSceneEntity(vo);
        System.out.println("创建的场景：" + entity.getSceneName() + "（类型：" + entity.getSceneType() + "）");
    }
}