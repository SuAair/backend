package com.myblog.controller;

import com.myblog.dto.Result;
import com.myblog.entity.Tag;
import com.myblog.mapper.TagMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tags")
@CrossOrigin
public class TagController {

    @Autowired private TagMapper tagMapper;

    @GetMapping
    public Result<List<Tag>> list() {
        return Result.success(tagMapper.selectAll());
    }

    @PostMapping
    public Result<Tag> create(@RequestBody Tag tag) {
        tagMapper.insert(tag);
        return Result.success(tag);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        tagMapper.deleteById(id);
        return Result.success();
    }
}
