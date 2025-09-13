package com.myblog.backend.mapper;

import com.myblog.backend.entity.Post;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PostMapper {
    /**
     * 获取所有文章
     * @return 文章列表
     */
    List<Post> findAll();

    /**
     * 获取用户文章
     * @param authorId 作者ID
     * @return 文章列表
     */
    List<Post> findByAuthorId(@Param("authorId") Long authorId);

    /**
     * 获取文章详情
     * @param postId 文章ID
     * @return 文章
     */
    Post findById(@Param("id") Long postId);

    /**
     * 创建文章
     * @param post 文章
     * @return 受影响的行数
     */
    int insert(Post post);

    /**
     * 删除文章
     * @param postId 文章ID
     * @return 受影响的行数
     */
    int delete(@Param("id") Long postId);
}
