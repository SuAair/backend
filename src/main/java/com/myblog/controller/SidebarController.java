package com.myblog.controller;

import com.myblog.dto.Result;
import com.myblog.entity.*;
import com.myblog.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/sidebar")
@CrossOrigin
public class SidebarController {

    @Autowired private CategoryMapper categoryMapper;
    @Autowired private TagMapper tagMapper;
    @Autowired private ArticleMapper articleMapper;
    @Autowired private FriendLinkMapper friendLinkMapper;

    @GetMapping
    public Result<Map<String, Object>> sidebar() {
        Map<String, Object> data = new HashMap<>();
        data.put("categories", categoryMapper.selectAll());
        data.put("tags", tagMapper.selectAll());
        data.put("hotArticles", articleMapper.selectHotArticles(5));
        data.put("links", friendLinkMapper.selectAll());
        return Result.success(data);
    }
}
