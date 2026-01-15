package com.smarthome.server.controller;

import com.smarthome.pojo.vo.DeviceSceneVO;
import com.smarthome.server.service.SceneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/scene")
public class SceneController {

    @Autowired
    private SceneService sceneService;

    // 创建场景
    @PostMapping("/create")
    public DeviceSceneVO createScene(@RequestBody DeviceSceneVO sceneVO) {
        return sceneService.createScene(sceneVO);
    }

    // 触发场景
    @PostMapping("/trigger/{sceneId}")
    public void triggerScene(@PathVariable String sceneId) {
        sceneService.triggerScene(sceneId);
    }

    // 列表查询场景
    @GetMapping("/list")
    public List<DeviceSceneVO> listScene() {
        return sceneService.listScene();
    }
}