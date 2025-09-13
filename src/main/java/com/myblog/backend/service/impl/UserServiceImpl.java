package com.myblog.backend.service.impl;

import com.myblog.backend.common.Result;
import com.myblog.backend.common.ServiceResultEnum;
import com.myblog.backend.dto.UserUpdateDTO;
import com.myblog.backend.entity.User;
import com.myblog.backend.mapper.UserMapper;
import com.myblog.backend.service.UserService;
import com.myblog.backend.util.MD5Util;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Resource
    private UserMapper userMapper;

    /**
     * 注册
     * @param username 用户名
     * @param password 密码
     * @param nickname 昵称
     * @return 注册结果
     */
    @Override
    public Result<User> register(String username, String password, String nickname) {
        // 检查用户名是否存在
        if(userMapper.findByUsername(username) != null){
            // 如果不为null，说明用户名已被占用，表示注册失败
            return Result.failure(ServiceResultEnum.SAME_LOGIN_NAME_EXIST.getResultCode(),
                                ServiceResultEnum.SAME_LOGIN_NAME_EXIST.getResult());
        }
        // 对密码进行加密处理
        String encryptedPassword = MD5Util.md5Encode(password,"UTF-8");
        User user = new User();
        user.setUsername(username);
        user.setPassword(encryptedPassword);
        user.setNickname(nickname);
        userMapper.insert(user);
        return Result.success(user);
    }

    /**
     * 登录
     * @param username 用户名
     * @param password 密码
     * @return 登录结果
     */
    @Override
    public Result<User> login(String username, String password) {
        User user = userMapper.findByUsername(username);
        if(user == null){
            // 如果用户不存在，登录失败
            return Result.failure(ServiceResultEnum.USER_NOT_EXIST.getResultCode(),
                                ServiceResultEnum.USER_NOT_EXIST.getResult());
        }
        if(user.getPassword().equals(MD5Util.md5Encode(password,"UTF-8"))){
            // 密码正确，返回用户信息
            return Result.success(user);
        }
        // 密码错误，登录失败
        return Result.failure(ServiceResultEnum.PASSWORD_ERROR.getResultCode(),
                            ServiceResultEnum.PASSWORD_ERROR.getResult());
    }

    /**
     * 更新用户信息
     * @param userUpdateDTO 修改信息
     * @return 更新结果
     */
    @Override
    public Result<User> update(long id, UserUpdateDTO userUpdateDTO) {
        User user = userMapper.findById(id);
        if(user == null){
            // 如果用户不存在，更新失败
            return Result.failure(ServiceResultEnum.USER_NOT_EXIST.getResultCode(),
                                ServiceResultEnum.USER_NOT_EXIST.getResult());
        }
        // 2. 将 DTO 里的新值，更新到查出来的 Entity 对象上
        // (如果密码不为空，才更新)
        if (userUpdateDTO.getPassword() != null && !userUpdateDTO.getPassword().isEmpty()) {
            user.setPassword(MD5Util.md5Encode(userUpdateDTO.getPassword(), "UTF-8"));
        }
        if (userUpdateDTO.getNickname() != null) {
            user.setNickname(userUpdateDTO.getNickname());
        }
        Integer update = userMapper.update(user);
        if(update > 0){
            // 更新成功，返回用户信息
            return Result.success(user);
        }
        return Result.failure(ServiceResultEnum.USER_UPDATE_FAILED.getResultCode(),
                            ServiceResultEnum.USER_UPDATE_FAILED.getResult());
    }
}
