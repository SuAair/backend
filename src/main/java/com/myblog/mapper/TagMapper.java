package com.myblog.mapper;

import com.myblog.entity.Tag;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface TagMapper {
    // 查询所有
    List<Tag> selectAll();
    
    // 查询文章的标签
    List<Tag> selectByArticleId(@Param("articleId") Long articleId);
    
    // 插入
    int insert(Tag tag);
    
    // 删除
    int deleteById(@Param("id") Long id);
    
    // 插入文章-标签关联
    int insertArticleTags(@Param("articleId") Long articleId, @Param("tagIds") List<Long> tagIds);
    
    // 删除文章-标签关联
    int deleteArticleTags(@Param("articleId") Long articleId);
}
