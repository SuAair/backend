package com.myblog.service.impl;

import com.myblog.entity.Article;
import com.myblog.entity.Tag;
import com.myblog.mapper.ArticleMapper;
import com.myblog.mapper.TagMapper;
import com.myblog.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
public class ArticleServiceImpl implements ArticleService {

    @Autowired private ArticleMapper articleMapper;
    @Autowired private TagMapper tagMapper;

    @Override
    public Map<String, Object> getList(Integer page, Integer size, Long categoryId, String keyword) {
        int offset = (page - 1) * size;
        Map<String, Object> params = new HashMap<>();
        params.put("offset", offset);
        params.put("size", size);
        params.put("published", true);  // 前台只查已发布
        if (categoryId != null) params.put("categoryId", categoryId);
        if (keyword != null && !keyword.isBlank()) params.put("keyword", keyword);

        List<Article> records = articleMapper.selectList(params);
        Long total = articleMapper.selectCount(params);

        for (Article article : records) {
            List<Tag> tags = tagMapper.selectByArticleId(article.getId());
            article.setTags(tags);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("records", records);
        result.put("total", total);
        result.put("pages", (total + size - 1) / size);
        result.put("current", page);
        result.put("size", size);
        return result;
    }

    @Override
    public Article getById(Long id) {
        Article article = articleMapper.selectById(id);
        if (article != null) {
            List<Tag> tags = tagMapper.selectByArticleId(id);
            article.setTags(tags);
        }
        return article;
    }

    @Override
    @Transactional
    public Article create(Article article, List<Long> tagIds) {
        articleMapper.insert(article);
        if (tagIds != null && !tagIds.isEmpty()) {
            tagMapper.insertArticleTags(article.getId(), tagIds);
        }
        return getById(article.getId());
    }

    @Override
    @Transactional
    public Article update(Article article, List<Long> tagIds) {
        articleMapper.update(article);
        tagMapper.deleteArticleTags(article.getId());
        if (tagIds != null && !tagIds.isEmpty()) {
            tagMapper.insertArticleTags(article.getId(), tagIds);
        }
        return getById(article.getId());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tagMapper.deleteArticleTags(id);
        articleMapper.deleteById(id);
    }

    @Override
    public void incrementViews(Long id) {
        articleMapper.incrementViews(id);
    }

    @Override
    public void like(Long id) {
        articleMapper.incrementLikes(id);
    }

    @Override
    public List<Article> getHotArticles(int limit) {
        return articleMapper.selectHotArticles(limit);
    }

    @Override
    public List<Article> search(String keyword) {
        return articleMapper.search(keyword);
    }

    @Override
    public List<Article> getAll() {
        Map<String, Object> params = new HashMap<>();
        params.put("offset", 0);
        params.put("size", 1000);
        List<Article> articles = articleMapper.selectList(params);
        for (Article article : articles) {
            List<Tag> tags = tagMapper.selectByArticleId(article.getId());
            article.setTags(tags);
        }
        return articles;
    }
}
