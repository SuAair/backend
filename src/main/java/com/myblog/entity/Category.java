package com.myblog.entity;

import lombok.Data;

@Data
public class Category {
    private Long id;
    private String name;
    private String slug;
    private Integer sort = 0;
    private Integer articleCount = 0;
}
