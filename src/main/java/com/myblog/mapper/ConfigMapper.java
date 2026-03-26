package com.myblog.mapper;

import com.myblog.entity.Config;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ConfigMapper {
    // 查询所有配置
    List<Config> selectAll();
    
    // 查询单个配置
    Config selectByKey(@Param("key") String key);
    
    // 更新配置
    int update(Config config);
    
    // 插入配置
    int insert(Config config);
}