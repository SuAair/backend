package com.myblog.controller;

import com.myblog.dto.Result;
import com.myblog.entity.Comment;
import com.myblog.mapper.CommentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/comments")
@CrossOrigin
public class CommentController {

    @Autowired private CommentMapper commentMapper;

    @GetMapping("/article/{articleId}")
    public Result<List<Comment>> listByArticle(@PathVariable Long articleId) {
        List<Comment> roots = commentMapper.selectRootByArticleId(articleId);
        // 递归填充 children
        for (Comment root : roots) {
            fillChildren(root);
        }
        return Result.success(roots);
    }

    private void fillChildren(Comment parent) {
        List<Comment> children = commentMapper.selectChildren(parent.getId());
        parent.setChildren(children);
        for (Comment child : children) {
            fillChildren(child);
        }
    }

    @PostMapping
    public Result<Comment> create(@RequestBody Comment comment) {
        comment.setChecked(true);
        commentMapper.insert(comment);
        return Result.success(comment);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        commentMapper.deleteById(id);
        return Result.success();
    }

    // 后台管理接口 - 获取所有评论
    @GetMapping("/admin")
    public Result<List<Comment>> adminList() {
        return Result.success(commentMapper.selectAllForAdmin());
    }
}
