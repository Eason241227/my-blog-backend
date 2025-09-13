package com.myblog.backend.mapper;

import com.myblog.backend.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {
    /**
     * 根据用户名查询用户
     * @param username 用户名
     * @return 用户实体
     */
    User findByUsername(@Param("username") String username);

    /**
     * 根据用户ID查询用户
     * @param id 用户ID
     * @return 用户实体
     */
    User findById(@Param("id") Long id);

    /**
     * 添加用户
     * @param user 用户实体
     * @return 影响的行数
     */
    Integer insert(User user);

    /**
     * 修改用户
     * @param user 用户实体
     * @return 影响的行数
     */
    Integer update(User user);
}
