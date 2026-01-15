package com.smarthome.server.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.smarthome.pojo.entity.DoorLock;
import org.apache.ibatis.annotations.Mapper;

/**
 * 门锁Mapper
 */
@Mapper
public interface DoorLockMapper extends BaseMapper<DoorLock> {
}