package com.myblog.backend.service;

import com.myblog.backend.common.Result;
import com.myblog.backend.common.ServiceResultEnum;
import com.myblog.backend.dto.UserUpdateDTO;
import com.myblog.backend.entity.User;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class UserServiceTest {
    @Resource
    private UserService userService;

    @Test
    void testRegister() {
        // 场景一:测试成功注册
        String username = "test_service_" + System.currentTimeMillis();
        Result<User> successResult = userService.register(username, "123", "测试业务层");
        // 断言-验证成功
        assertNotNull(successResult);
        assertTrue(successResult.isSuccess()); // 验证isSuccess()为true
        assertNotNull(successResult.getData()); // 验证data不为null
        assertEquals(username, successResult.getData().getUsername()); // 验证用户名是否正确
        System.err.println("成功注册测试通过:" + successResult.getData());

        // 场景二:测试用户名已存在的失败注册
        Result<User> failureResult = userService.register(username, "123", "重复用户");
        // 断言-验证失败
        assertNotNull(failureResult);
        assertFalse(failureResult.isSuccess());
        assertEquals(ServiceResultEnum.SAME_LOGIN_NAME_EXIST.getResultCode(), failureResult.getResultCode());
        System.err.println("失败注册测试通过:" + failureResult.getMessage());
    }

    @Test
    void testLogin() {
        String username = "test_service_" + System.currentTimeMillis();
        String password = "123";
        Result<User> successResult = userService.register(username, password, "测试业务层");
        // 断言 注册成功
        assertNotNull(successResult);
        assertTrue(successResult.isSuccess());
        assertNotNull(successResult.getData());
        assertEquals(username, successResult.getData().getUsername());
        // 登录
        Result<User> successResult1 = userService.login(username, password);
        // 断言-验证成功
        assertNotNull(successResult1);
        assertTrue(successResult1.isSuccess());
        assertNotNull(successResult1.getData());
        assertEquals(username, successResult1.getData().getUsername());
        System.err.println("登录测试通过:" + successResult1.getData());

        // 测试用户名不存在的登录
        Result<User> failureResult1 = userService.login("not_exist_username", password);
        // 断言-验证失败
        assertNotNull(failureResult1);
        assertFalse(failureResult1.isSuccess());
        assertEquals(ServiceResultEnum.LOGIN_NAME_NOT_EXIST.getResultCode(), failureResult1.getResultCode());
        System.err.println("用户名不存在登录测试通过:" + failureResult1.getMessage());

        // 测试密码错误的登录
        Result<User> failureResult2 = userService.login(username, "wrong_password");
        // 断言-验证失败
        assertNotNull(failureResult2);
        assertFalse(failureResult2.isSuccess());
        assertEquals(ServiceResultEnum.PASSWORD_ERROR.getResultCode(), failureResult2.getResultCode());
        System.err.println("密码错误登录测试通过:" + failureResult2.getMessage());
    }

    @Test
    void testUpdate() {
        String username = "test_service_" + System.currentTimeMillis();
        String password = "123";
        Result<User> successResult = userService.register(username, password, "修改前");
        // 断言 注册成功
        assertNotNull(successResult);
        assertTrue(successResult.isSuccess());
        assertNotNull(successResult.getData());
        assertEquals(username, successResult.getData().getUsername());
        // 获取注册的用户ID
        long userId = successResult.getData().getId();
        // 修改
        UserUpdateDTO userUpdateDTO = new UserUpdateDTO();
        userUpdateDTO.setPassword("123");
        userUpdateDTO.setNickname("修改后");
        Result<User> updateResult = userService.update(userId, userUpdateDTO);
        // 断言-验证成功
        assertNotNull(updateResult);
        assertTrue(updateResult.isSuccess());
        assertNotNull(updateResult.getData());
    }
}
