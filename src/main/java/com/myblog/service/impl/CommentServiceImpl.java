package com.myblog.service.impl;

import com.myblog.entity.Comment;
import com.myblog.mapper.CommentMapper;
import com.myblog.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentMapper commentMapper;

    @Override
    public List<Comment> getByArticleId(Long articleId) {
        // 查根评论，再递归填充子评论
        List<Comment> roots = commentMapper.selectRootByArticleId(articleId);
        for (Comment root : roots) {
            fillChildren(root);
        }
        return roots;
    }

    private void fillChildren(Comment parent) {
        List<Comment> children = commentMapper.selectChildren(parent.getId());
        parent.setChildren(children);
        for (Comment child : children) {
            fillChildren(child);
        }
    }

    @Override
    @Transactional
    public Comment create(Comment comment) {
        comment.setChecked(true);
        commentMapper.insert(comment);
        return comment;
    }

    @Override
    @Transactional
    public void delete(Long id) {
        commentMapper.deleteById(id);
    }

    @Override
    public List<Comment> getPending() {
        // 暂无待审核逻辑，返回空列表
        return java.util.Collections.emptyList();
    }

    @Override
    @Transactional
    public void approve(Long id) {
        // 暂无审核逻辑
    }

    @Override
    public int countByArticle(Long articleId) {
        return commentMapper.countByArticleId(articleId);
    }
}
