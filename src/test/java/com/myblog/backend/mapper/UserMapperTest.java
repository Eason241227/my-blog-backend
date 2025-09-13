package com.myblog.backend.mapper;

import com.myblog.backend.entity.User;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Transactional
public class UserMapperTest {
    @Resource
    private UserMapper userMapper;

    /** 测试 findByUsername 方法 */
    @Test
    public void testFindByUsername() {
        User user = new User("admin02","123","test");
        Integer rows = userMapper.insert(user);
        // 断言 插入成功
        assertEquals(1, rows);
        // 获取插入用户的用户名
        String username = user.getUsername();
        User user1 = userMapper.findByUsername(username);
        // 断言 查询成功
        assertNotNull(user1);
        assertEquals(username, user1.getUsername());
    }

    /** 测试 findById 方法 */
    @Test
    public void testFindById() {
        User user = new User("admin01","123","test");
        Integer rows = userMapper.insert(user);
        // 断言 插入成功
        assertEquals(1, rows);
        // 获取插入用户的id
        Long id = user.getId();
        User user1 = userMapper.findById(id);
        // 断言 查询成功
        assertNotNull(user1);
        assertEquals(id, user1.getId());
    }

    /** 测试 insert 方法 */
    @Test
    public void testInsert() {
        User user = new User();
        user.setUsername("test_insert_" + System.currentTimeMillis());
        user.setPassword("123");
        user.setNickname("测试插入");
        int rows = userMapper.insert(user);
        assertEquals(1, rows);
        assertNotNull(user.getId());
    }

    /** 测试 update 方法 */
    @Test
    public void testUpdate() {
        User user = new User();
        user.setUsername("test_update_" + System.currentTimeMillis());
        user.setPassword("123");
        user.setNickname("测试更新");
        // 插入
        int rows = userMapper.insert(user);
        // 断言 插入成功
        assertEquals(1, rows);
        // 创建一个更新对象
        User updatedUser = new User();
        updatedUser.setId(user.getId());
        updatedUser.setUsername("test_update_" + System.currentTimeMillis());
        updatedUser.setPassword("123");
        updatedUser.setNickname("测试更新-修改");
        // 更新
        int rows1 = userMapper.update(updatedUser);
        // 断言 更新成功
        assertEquals(1, rows1);
    }
}
