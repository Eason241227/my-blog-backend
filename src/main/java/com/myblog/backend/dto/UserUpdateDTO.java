package com.myblog.backend.dto;

import lombok.Data;

@Data
public class UserUpdateDTO {
    private String password;
    private String nickname;
}
