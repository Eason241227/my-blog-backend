package com.myblog.backend.controller;

import com.myblog.backend.common.Result;
import com.myblog.backend.common.ServiceResultEnum;
import com.myblog.backend.dto.LoginRequestDTO;
import com.myblog.backend.dto.RegisterRequestDTO;
import com.myblog.backend.dto.UserUpdateDTO;
import com.myblog.backend.entity.User;
import com.myblog.backend.service.UserService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Resource
    private UserService userService;

    @PostMapping("/register")
    public Result<User> register(@RequestBody RegisterRequestDTO registerRequestDTO){
        return userService.register(registerRequestDTO.getUsername(),
                                    registerRequestDTO.getPassword(),
                                    registerRequestDTO.getNickname());
    }


    @PostMapping("/login")
    public Result<User> login(@RequestBody LoginRequestDTO loginRequestDTO, HttpSession session){
        Result<User> loginResult = userService.login(loginRequestDTO.getUsername(),
                                            loginRequestDTO.getPassword());
        if(loginResult.isSuccess()){
            session.setAttribute("loginUserId", loginResult.getData().getId());
        }
        return loginResult;
    }

    @PutMapping("/{id}")
    public Result<User> update(@PathVariable Long id,@RequestBody UserUpdateDTO userUpdateDTO, HttpSession session){
        Object currentUserIdObj = session.getAttribute("loginUserId");
        if(currentUserIdObj == null){
            return Result.failure(ServiceResultEnum.USER_NOT_LOGIN.getResultCode(),
                                ServiceResultEnum.USER_NOT_LOGIN.getResult());
        }
        Long currentUserId = (Long) currentUserIdObj;
        if(!currentUserId.equals(id)){
            return Result.failure(ServiceResultEnum.USER_NO_AUTH.getResultCode(),
                                ServiceResultEnum.USER_NO_AUTH.getResult());
        }
        return userService.update(id, userUpdateDTO);
    }
}
