package com.myblog.backend.service;

import com.myblog.backend.common.Result;
import com.myblog.backend.dto.UserUpdateDTO;
import com.myblog.backend.entity.User;

public interface UserService {
    /**
     * 用户注册
     * @param username 用户名
     * @param password 密码
     * @param nickname 昵称
     * @return 注册成功后的实体(包括id)
     */
    Result<User> register(String username, String password, String nickname);

    /**
     * 用户登录
     * @param username 用户名
     * @param password 密码
     * return 登录成功后的实体(包括id)
     */
    Result<User> login(String username, String password);

    /**
     * 修改用户信息
     * @param userUpdateDTO 修改信息
     * @return 修改成功后的实体(包括id)
     */
    Result<User> update(long id, UserUpdateDTO userUpdateDTO);
}
