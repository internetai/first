package com.smarthome.server.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface MyBaseMapper<T> extends BaseMapper<T> {
    // 批量插入（排除null字段）
    @Insert("<script>" +
            "insert into ${tableName} " +
            "<trim prefix='(' suffix=')' suffixOverrides=','> " +
            "<foreach collection='list' item='item' index='index' separator=','> " +
            "<foreach collection='item.columnMap' item='val' index='key' separator=','> " +
            " ${key} " +
            "</foreach> " +
            "</foreach> " +
            "</trim> " +
            "values " +
            "<foreach collection='list' item='item' index='index' separator=','> " +
            "<trim prefix='(' suffix=')' suffixOverrides=','> " +
            "<foreach collection='item.columnMap' item='val' index='key' separator=','> " +
            " #{item.${key}} " +
            "</foreach> " +
            "</trim> " +
            "</foreach> " +
            "</script>")
    int insertBatchSomeColumn(@Param("list") List<T> list, @Param("tableName") String tableName);
}