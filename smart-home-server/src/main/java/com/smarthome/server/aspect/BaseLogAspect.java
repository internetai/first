package com.smarthome.server.aspect;

import com.smarthome.pojo.entity.BaseLog;
import com.smarthome.pojo.entity.User;
import com.smarthome.server.mapper.UserMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import org.slf4j.Logger;

/**
 * 日志切面基类：抽离各日志切面的通用保存逻辑
 */
public abstract class BaseLogAspect<T extends BaseLog> {
    @Resource
    protected UserMapper userMapper;
    protected Logger log;

    /**
     * 通用日志保存方法
     */
    protected void saveLog(T logEntity, String currentUserId, int status, String errorMsg, long startTime) {
        // 补充用户名
        User user = userMapper.selectOne(
                new LambdaQueryWrapper<User>()
                        .eq(User::getUserId, currentUserId)
                        .eq(User::getIsDeleted, 0)
        );
        if (user != null) {
            logEntity.setUsername(user.getUsername());
        }

        // 设置状态和错误信息
        logEntity.setStatus(status);
        logEntity.setErrorMsg(errorMsg);

        // 调用子类实现的保存方法
        doSaveLog(logEntity);

        // 打印日志
        long costTime = System.currentTimeMillis() - startTime;
        if (status == 1) {
            log.info("【{}】执行成功，耗时：{}ms，日志ID：{}",
                    getLogType(), costTime, logEntity.getId());
        } else {
            log.error("【{}】执行失败，错误：{}", getLogType(), errorMsg);
        }
    }

    /**
     * 子类实现：保存日志到数据库
     */
    protected abstract void doSaveLog(T logEntity);

    /**
     * 子类实现：日志类型（如"系统日志"）
     */
    protected abstract String getLogType();
}