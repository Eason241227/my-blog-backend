package com.myblog.backend.dto;

import lombok.Data;

@Data
public class CommentCreateDTO {
    private Long id;
    private Long postId;
    private String authorName;
    private String email;
    private String content;

    public CommentCreateDTO() {
    }

    public CommentCreateDTO(Long postId, String authorName, String content) {
        this.postId = postId;
        this.authorName = authorName;
        this.content = content;
    }

    public CommentCreateDTO(Long id, Long postId, String authorName, String content) {
        this.id = id;
        this.postId = postId;
        this.authorName = authorName;
        this.content = content;
    }

    public CommentCreateDTO(Long id, Long postId, String authorName, String email, String content) {
        this.id = id;
        this.postId = postId;
        this.authorName = authorName;
        this.email = email;
        this.content = content;
    }
}
