package com.myblog.mapper;

import com.myblog.entity.Comment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface CommentMapper {
    // 查询文章的根评论
    List<Comment> selectRootByArticleId(@Param("articleId") Long articleId);
    
    // 查询子评论
    List<Comment> selectChildren(@Param("parentId") Long parentId);
    
    // 插入
    int insert(Comment comment);
    
    // 删除
    int deleteById(@Param("id") Long id);
    
    // 统计文章评论数
    int countByArticleId(@Param("articleId") Long articleId);
    
    // 查询所有评论（后台用）
    List<Comment> selectAllForAdmin();
    
    // 统计总评论数
    Long countAll();
}
