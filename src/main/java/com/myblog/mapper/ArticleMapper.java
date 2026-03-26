package com.myblog.mapper;

import com.myblog.entity.Article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

@Mapper
public interface ArticleMapper {
    // 查询列表（支持分页、分类、关键词筛选）
    List<Article> selectList(Map<String, Object> params);
    
    // 统计总数
    Long selectCount(Map<String, Object> params);
    
    // 查询单个
    Article selectById(@Param("id") Long id);
    
    // 查询热门文章
    List<Article> selectHotArticles(@Param("limit") int limit);
    
    // 查询所有（后台用）
    List<Article> selectAll(Map<String, Object> params);
    
    // 插入
    int insert(Article article);
    
    // 更新
    int update(Article article);
    
    // 删除
    int deleteById(@Param("id") Long id);
    
    // 增加阅读数
    int incrementViews(@Param("id") Long id);
    
    // 增加点赞数
    int incrementLikes(@Param("id") Long id);
    
    // 搜索
    List<Article> search(@Param("keyword") String keyword);
    
    // 统计：已发布文章数
    Long countPublished();
    
    // 统计：总阅读量
    Long sumViews();
    
    // 统计：总点赞量
    Long sumLikes();
    
    // 统计：所有文章数（含草稿）
    Long countAll();
}
