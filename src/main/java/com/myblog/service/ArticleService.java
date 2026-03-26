package com.myblog.service;

import com.myblog.entity.Article;
import java.util.List;
import java.util.Map;

public interface ArticleService {
    Map<String, Object> getList(Integer page, Integer size, Long categoryId, String keyword);
    Article getById(Long id);
    Article create(Article article, List<Long> tagIds);
    Article update(Article article, List<Long> tagIds);
    void delete(Long id);
    void incrementViews(Long id);
    void like(Long id);
    List<Article> getHotArticles(int limit);
    List<Article> search(String keyword);
    List<Article> getAll();
}
