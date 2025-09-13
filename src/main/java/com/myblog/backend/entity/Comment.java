package com.myblog.backend.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Comment {
    private Long id;
    private Long postId;
    private String authorName;
    private String email;
    private String content;
    private LocalDateTime createTime;

    public Comment(Long postId, String authorName,String content) {
        this.postId = postId;
        this.authorName = authorName;
        this.content = content;
    }

    public Comment(Long postId, String authorName, String email, String content) {
        this.postId = postId;
        this.authorName = authorName;
        this.email = email;
        this.content = content;
    }

    public Comment(Long id, Long postId, String authorName, String email, String content, LocalDateTime createTime) {
        this.id = id;
        this.postId = postId;
        this.authorName = authorName;
        this.email = email;
        this.content = content;
        this.createTime = createTime;
    }
}
