package com.myblog.controller;

import com.myblog.dto.Result;
import com.myblog.entity.Config;
import com.myblog.mapper.ConfigMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/config")
@CrossOrigin
public class ConfigController {

    @Autowired private ConfigMapper configMapper;

    // 获取所有配置（前台用，返回 Map）
    @GetMapping
    public Result<Map<String, String>> getAll() {
        List<Config> configs = configMapper.selectAll();
        Map<String, String> map = new HashMap<>();
        for (Config c : configs) {
            map.put(c.getConfigKey(), c.getConfigValue());
        }
        return Result.success(map);
    }

    // 获取配置列表（后台用，返回 List）
    @GetMapping("/admin")
    public Result<List<Config>> adminList() {
        return Result.success(configMapper.selectAll());
    }

    // 更新单个配置
    @PutMapping("/{key}")
    public Result<Void> update(@PathVariable String key, @RequestBody Map<String, String> body) {
        Config config = new Config();
        config.setConfigKey(key);
        config.setConfigValue(body.get("value"));
        configMapper.update(config);
        return Result.success();
    }

    // 批量更新配置
    @PutMapping("/batch")
    public Result<Void> batchUpdate(@RequestBody Map<String, String> configs) {
        for (Map.Entry<String, String> entry : configs.entrySet()) {
            Config config = new Config();
            config.setConfigKey(entry.getKey());
            config.setConfigValue(entry.getValue());
            configMapper.update(config);
        }
        return Result.success();
    }
}