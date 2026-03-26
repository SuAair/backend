package com.myblog.controller;

import com.myblog.dto.Result;
import com.myblog.mapper.ArticleMapper;
import com.myblog.mapper.CategoryMapper;
import com.myblog.mapper.CommentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/stats")
@CrossOrigin
public class StatsController {

    @Autowired private ArticleMapper articleMapper;
    @Autowired private CategoryMapper categoryMapper;
    @Autowired private CommentMapper commentMapper;

    @GetMapping
    public Result<Map<String, Object>> getStats() {
        Map<String, Object> stats = new HashMap<>();
        
        // 文章总数（已发布）
        stats.put("articles", articleMapper.countPublished());
        
        // 评论总数
        stats.put("comments", commentMapper.countAll());
        
        // 总阅读量
        stats.put("views", articleMapper.sumViews());
        
        // 总点赞量
        stats.put("likes", articleMapper.sumLikes());
        
        // 分类数量
        stats.put("categories", categoryMapper.countAll());
        
        return Result.success(stats);
    }
}
