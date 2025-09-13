package com.myblog.backend.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Post {
    private Long id;
    private Long authorId;
    private String title;
    private String content;
    private LocalDateTime createTime;

    public Post() {
    }

    public Post(Long id, Long authorId, String title, String content) {
        this.id = id;
        this.authorId = authorId;
        this.title = title;
        this.content = content;
    }
}
