package com.smarthome.server.controller;

import com.smarthome.pojo.entity.Bracelet;
import com.smarthome.server.service.BraceletService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 手环基础管理控制器
 * 路径前缀：/bracelet
 * 适配Bracelet实体类所有字段
 */
@RestController
@RequestMapping("/bracelet")
public class BraceletController {

    private final BraceletService braceletService;

    // 构造器注入Service
    public BraceletController(BraceletService braceletService) {
        this.braceletService = braceletService;
    }

    /**
     * 新增手环
     */
    @PostMapping("/add")
    public Bracelet addBracelet(@RequestBody Bracelet bracelet) {
        return braceletService.saveBracelet(bracelet);
    }

    /**
     * 根据braceletId查询手环信息
     */
    @GetMapping("/info/{braceletId}")
    public Bracelet getBraceletInfo(@PathVariable String braceletId) {
        return braceletService.getBraceletByBraceletId(braceletId);
    }

    /**
     * 查询用户绑定的所有手环
     */
    @GetMapping("/user/{userId}")
    public List<Bracelet> listUserBracelets(@PathVariable String userId) {
        return braceletService.listBraceletByUserId(userId);
    }

    /**
     * 绑定手环到用户
     */
    @PutMapping("/bind")
    public boolean bindUser(
            @RequestParam String braceletId,
            @RequestParam String userId) {
        return braceletService.bindUser(braceletId, userId);
    }

    /**
     * 更新手环在线状态
     */
    @PutMapping("/status")
    public boolean updateOnlineStatus(
            @RequestParam String braceletId,
            @RequestParam Integer isOnline) {
        return braceletService.updateOnlineStatus(braceletId, isOnline);
    }

    /**
     * 更新手环电量
     */
    @PutMapping("/battery")
    public boolean updateBattery(
            @RequestParam String braceletId,
            @RequestParam Integer battery) {
        return braceletService.updateBattery(braceletId, battery);
    }
}