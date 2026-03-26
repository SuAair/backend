package com.myblog.entity;

import lombok.Data;

@Data
public class FriendLink {
    private Long id;
    private String name;
    private String url;
    private String avatar;
    private String description;
    private Integer sort = 0;
    private Boolean checked = true;
}
