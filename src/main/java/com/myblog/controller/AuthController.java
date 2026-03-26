package com.myblog.controller;

import com.myblog.dto.Result;
import com.myblog.entity.User;
import com.myblog.mapper.UserMapper;
import com.myblog.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    @Autowired private UserMapper userMapper;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private JwtUtil jwtUtil;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");
        User user = userMapper.selectByUsername(username);
        if (user == null || !passwordEncoder.matches(password, user.getPassword())) {
            return Result.unauthorized("用户名或密码错误");
        }
        String token = jwtUtil.generateToken(user.getId(), user.getUsername(), user.getRole());
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("user", user);
        return Result.success(data);
    }

    @PostMapping("/register")
    public Result<User> register(@RequestBody User user) {
        if (userMapper.selectByUsername(user.getUsername()) != null) {
            return Result.error("用户名已存在");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("USER");
        userMapper.insert(user);
        user.setPassword(null);
        return Result.success(user);
    }

    @GetMapping("/me")
    public Result<User> me(@RequestHeader(value = "Authorization", required = false) String auth) {
        if (auth == null || !auth.startsWith("Bearer ")) {
            return Result.unauthorized("未登录");
        }
        try {
            Map<String, Object> claims = jwtUtil.parseToken(auth.substring(7));
            Long userId = ((Number) claims.get("userId")).longValue();
            User user = userMapper.selectById(userId);
            if (user != null) user.setPassword(null);
            return Result.success(user);
        } catch (Exception e) {
            return Result.unauthorized("token无效");
        }
    }
}
