package com.myblog.entity;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class Article {
    private Long id;
    private String title;
    private String summary;
    private String content;
    private String coverImage;
    private Integer views = 0;
    private Integer likes = 0;
    private Boolean published = false;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long categoryId;
    private String categoryName;
    private List<Tag> tags;
    private Integer commentCount = 0;
}
