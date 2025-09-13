package com.myblog.backend.service;

import com.myblog.backend.common.Result;
import com.myblog.backend.dto.PostCreateDTO;
import com.myblog.backend.entity.Post;

import java.util.List;

public interface PostService {
    /**
     * 获取所有文章
     * @return Result
     */
    Result<List<Post>> findAll();

    /**
     * 根据作者id获取文章
     * @param authorId 作者id
     * @return Result
     */
    Result<List<Post>> findByAuthorId(Long authorId);

    /**
     * 根据文章id获取文章
     * @param postId 文章id
     * @return Result
     */
    Result<Post> findById(Long postId);

    /**
     * 删除文章
     * @param postId 文章id
     * @return 受影响的行数
     */
    Result<Integer> delete(Long postId);

    /**
     * 创建文章
     * @param postCreateDTO 文章创建信息
     * @return 文章
     */
    Result<Post> createPost(PostCreateDTO postCreateDTO);
}
