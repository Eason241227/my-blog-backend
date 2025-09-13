package com.myblog.backend.dto;

import lombok.Data;

@Data
public class PostCreateDTO {
    private Long id;
    private Long authorId;
    private String title;
    private String content;
    private String createTime;

    public PostCreateDTO(long authorId, String title, String content) {
        this.authorId = authorId;
        this.title = title;
        this.content = content;
    }


}
