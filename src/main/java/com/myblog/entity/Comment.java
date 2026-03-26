package com.myblog.entity;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class Comment {
    private Long id;
    private Long articleId;
    private Long parentId;
    private Long userId;
    private String nickname;
    private String avatar;
    private String email;
    private String content;
    private Boolean checked = true;
    private LocalDateTime createdAt;
    private List<Comment> children;
}
