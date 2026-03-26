package com.myblog.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class User {
    private Long id;
    private String username;
    private String password;
    private String nickname;
    private String avatar;
    private String email;
    private String role = "USER";
    private String bio;
    private LocalDateTime createdAt;
}
