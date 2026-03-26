package com.myblog.service;

import com.myblog.entity.Comment;
import java.util.List;

public interface CommentService {
    List<Comment> getByArticleId(Long articleId);
    Comment create(Comment comment);
    void delete(Long id);
    List<Comment> getPending();
    void approve(Long id);
    int countByArticle(Long articleId);
}
