package com.smarthome.common.utils;

import com.smarthome.pojo.entity.BaseLog;
import org.slf4j.Logger;


import java.util.function.Consumer;
import java.util.function.Function;

public class LogSaveUtils {
    /**
     * 通用日志保存方法（移除Logger作为回调参数）
     */
    public static <T extends BaseLog> void saveLog(
            T logEntity,
            String currentUserId,
            int status,
            String errorMsg,
            long startTime,
            Logger log, // 直接传入Logger对象，而非通过回调传递
            String logType,
            Function<String, String> usernameCallback, // 回调仅传递必要参数
            Consumer<T> saveLogCallback
    ) {
        // 1. 回调获取用户名（仅传递用户ID）
        String username = usernameCallback.apply(currentUserId);
        if (username != null) {
            logEntity.setUsername(username);
        }

        // 2. 设置状态和错误信息
        logEntity.setStatus(status);
        logEntity.setErrorMsg(errorMsg);

        // 3. 回调保存日志
        saveLogCallback.accept(logEntity);

        // 4. 打印日志（直接使用传入的log对象）
        long costTime = System.currentTimeMillis() - startTime;
        if (status == 1) {
            log.info("【{}】执行成功，用户ID：{}，耗时：{}ms，日志ID：{}",
                    logType, currentUserId, costTime, logEntity.getId());
        } else {
            log.error("【{}】执行失败，用户ID：{}，错误信息：{}",
                    logType, currentUserId, errorMsg);
        }
    }
}