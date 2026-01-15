package com.smarthome.pojo.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 系统日志实体：继承BaseLog，仅保留特有字段（无则空）
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_system_log")
public class SystemLog extends BaseLog {
    // 无特有字段，直接继承BaseLog即可
}