package com.myblog.controller;

import com.myblog.dto.Result;
import com.myblog.entity.Article;
import com.myblog.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/articles")
@CrossOrigin
public class ArticleController {

    @Autowired private ArticleService articleService;

    @GetMapping
    public Result<Map<String, Object>> list(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "9") Integer size,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String keyword) {
        return Result.success(articleService.getList(page, size, categoryId, keyword));
    }

    @GetMapping("/hot")
    public Result<List<Article>> hot(@RequestParam(defaultValue = "5") Integer limit) {
        return Result.success(articleService.getHotArticles(limit));
    }

    @GetMapping("/{id}")
    public Result<Article> detail(@PathVariable Long id) {
        Article article = articleService.getById(id);
        if (article == null) return Result.error("文章不存在");
        // 增加浏览量
        articleService.incrementViews(id);
        return Result.success(article);
    }

    @PostMapping
    public Result<Article> create(@RequestBody Map<String, Object> body) {
        Article article = new Article();
        article.setTitle((String) body.get("title"));
        article.setSummary((String) body.get("summary"));
        article.setContent((String) body.get("content"));
        article.setCoverImage((String) body.get("coverImage"));
        article.setPublished(body.get("published") != null && (Boolean) body.get("published"));
        if (body.get("categoryId") != null) {
            article.setCategoryId(((Number) body.get("categoryId")).longValue());
        }
        @SuppressWarnings("unchecked")
        List<Long> tagIds = (List<Long>) body.get("tagIds");
        return Result.success(articleService.create(article, tagIds));
    }

    @PutMapping("/{id}")
    public Result<Article> update(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        Article article = new Article();
        article.setId(id);
        article.setTitle((String) body.get("title"));
        article.setSummary((String) body.get("summary"));
        article.setContent((String) body.get("content"));
        article.setCoverImage((String) body.get("coverImage"));
        article.setPublished(body.get("published") != null && (Boolean) body.get("published"));
        if (body.get("categoryId") != null) {
            article.setCategoryId(((Number) body.get("categoryId")).longValue());
        }
        @SuppressWarnings("unchecked")
        List<Long> tagIds = (List<Long>) body.get("tagIds");
        return Result.success(articleService.update(article, tagIds));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        articleService.delete(id);
        return Result.success();
    }

    @PostMapping("/{id}/like")
    public Result<Void> like(@PathVariable Long id) {
        articleService.like(id);
        return Result.success();
    }

    @GetMapping("/search")
    public Result<List<Article>> search(@RequestParam String keyword) {
        return Result.success(articleService.search(keyword));
    }

    // 后台管理接口 - 查所有文章（包括草稿）
    @GetMapping("/admin")
    public Result<List<Article>> adminList() {
        return Result.success(articleService.getAll());
    }
}
