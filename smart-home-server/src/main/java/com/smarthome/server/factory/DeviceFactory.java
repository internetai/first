package com.smarthome.server.factory;

import com.smarthome.pojo.entity.BaseDevice;
import com.smarthome.pojo.entity.AirConditioner;
import com.smarthome.pojo.entity.Curtain;
import com.smarthome.pojo.entity.DoorLock;
import com.smarthome.pojo.entity.Light;
import com.smarthome.pojo.entity.Refrigerator;
import com.smarthome.server.service.DeviceOperationService;
import com.smarthome.server.service.impl.AirConditionerServiceImpl;
import com.smarthome.server.service.impl.CurtainServiceImpl;
import com.smarthome.server.service.impl.DoorLockServiceImpl;
import com.smarthome.server.service.impl.LightServiceImpl;
import com.smarthome.server.service.impl.RefrigeratorServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 设备工厂类
 * 职责：1. 创建设备实体 2. 获取设备对应的Service
 */
@Component
public class DeviceFactory {

    // ========== 新增：注入所有设备Service（Spring自动注入，避免new创建） ==========
    @Autowired
    private AirConditionerServiceImpl airConditionerService;
    @Autowired
    private CurtainServiceImpl curtainService;
    @Autowired
    private DoorLockServiceImpl doorLockService;
    @Autowired
    private LightServiceImpl lightService;
    @Autowired
    private RefrigeratorServiceImpl refrigeratorService;

    /**
     * 根据设备类型字符串创建对应实体（修复类型不匹配）
     */
    public BaseDevice createDeviceEntity(String deviceType) {
        // 使用增强switch表达式（解决提示），返回BaseDevice类型
        return switch (deviceType) {
            case "airConditioner" -> new AirConditioner();
            case "curtain" -> new Curtain();
            case "doorLock" -> new DoorLock();
            case "light" -> new Light();
            case "refrigerator" -> new Refrigerator();
            default -> throw new IllegalArgumentException("不支持的设备类型：" + deviceType);
        };
    }

    /**
     * 新增：根据设备类型获取对应Service（解决“无法解析getDeviceService”错误）
     * @param deviceType 设备类型（airConditioner/curtain/doorLock/light/refrigerator）
     * @return 统一的DeviceOperationService接口
     */
    public DeviceOperationService getDeviceService(String deviceType) {
        // 与createDeviceEntity保持一致的switch风格
        return switch (deviceType) {
            case "airConditioner" -> airConditionerService;
            case "curtain" -> curtainService;
            case "doorLock" -> doorLockService;
            case "light" -> lightService;
            case "refrigerator" -> refrigeratorService;
            default -> throw new IllegalArgumentException("不支持的设备类型：" + deviceType);
        };
    }

    // 示例调用：消除“未使用”警告
    public static void main(String[] args) {
        DeviceFactory factory = new DeviceFactory();
        // 测试创建实体
        BaseDevice airConditioner = factory.createDeviceEntity("airConditioner");
        System.out.println("创建的设备实体：" + airConditioner.getClass().getSimpleName());

        // 测试获取Service（注：main方法中无法注入Spring Bean，仅作语法示例）
        // DeviceOperationService service = factory.getDeviceService("light");
        // System.out.println("获取的设备Service：" + service.getClass().getSimpleName());
    }
}