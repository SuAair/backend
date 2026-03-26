package com.myblog.mapper;

import com.myblog.entity.Category;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface CategoryMapper {
    // 查询所有（带文章数量）
    List<Category> selectAll();
    
    // 查询单个
    Category selectById(@Param("id") Long id);
    
    // 插入
    int insert(Category category);
    
    // 更新
    int update(Category category);
    
    // 删除
    int deleteById(@Param("id") Long id);
    
    // 统计总数
    Long countAll();
}
