package com.smarthome.server.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * MyBatis-Plus字段自动填充配置：统一处理创建时间、更新时间等公共字段
 */
@Component
public class MyMetaObjectHandler implements MetaObjectHandler {

    // 插入操作时填充字段
    @Override
    public void insertFill(MetaObject metaObject) {
        this.strictInsertFill(metaObject, "createTime", Date.class, new Date());
        this.strictInsertFill(metaObject, "updateTime", Date.class, new Date());
        this.strictInsertFill(metaObject, "isOnline", Integer.class, 1); // 设备默认在线
        this.strictInsertFill(metaObject, "isDeleted", Integer.class, 0); // 逻辑删除默认未删除
    }

    // 更新操作时填充字段
    @Override
    public void updateFill(MetaObject metaObject) {
        this.strictUpdateFill(metaObject, "updateTime", Date.class, new Date());
    }
}