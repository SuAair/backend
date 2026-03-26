package com.myblog.controller;

import com.myblog.dto.Result;
import com.myblog.entity.Comment;
import com.myblog.mapper.ArticleMapper;
import com.myblog.mapper.CommentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin
public class AdminController {

    @Autowired private CommentMapper commentMapper;
    @Autowired private ArticleMapper articleMapper;

    /** 后台统计数据 */
    @GetMapping("/stats")
    public Result<Map<String, Object>> stats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("articles", articleMapper.countAll());
        stats.put("comments", commentMapper.countAll());
        stats.put("views", articleMapper.sumViews());
        stats.put("likes", articleMapper.sumLikes());
        return Result.success(stats);
    }

    /** 所有评论列表 */
    @GetMapping("/comments")
    public Result<List<Comment>> comments() {
        return Result.success(commentMapper.selectAllForAdmin());
    }

    /** 删除评论 */
    @DeleteMapping("/comments/{id}")
    public Result<Void> deleteComment(@PathVariable Long id) {
        commentMapper.deleteById(id);
        return Result.success();
    }
}
