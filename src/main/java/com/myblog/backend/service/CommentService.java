package com.myblog.backend.service;

import com.myblog.backend.common.Result;
import com.myblog.backend.dto.CommentCreateDTO;
import com.myblog.backend.entity.Comment;

import java.util.List;

public interface CommentService {

    /**
     * 根据id获取评论
     * @param id 评论id
     * @return 评论
     */
    Result<Comment> findById(Long id);

    /**
     * 根据文章id获取评论
     * @param postId 文章id
     * @return 评论列表
     */
    Result<List<Comment>> findByPostId(Long postId);

    /**
     * 根据文章id获取评论数量
     * @param postId 文章id
     * @return 评论数量
     */
    Result<Integer> countByPostId(Long postId);

    /**
     * 创建评论
     * @param commentCreateDTO 创建的评论
     * @return 创建的评论
     */
    Result<Comment> createComment(CommentCreateDTO commentCreateDTO);

    /**
     * 删除评论
     * @param id 评论id
     * @return 删除的评论数量
     */
    Result<Integer> delete(Long id);

    /**
     * 根据作者名称获取评论
     * @param authorName 作者名称
     * @return 评论列表
     */
    Result<List<Comment>> findByAuthorName(String authorName);

    /**
     * 根据作者名称获取评论数量
     * @param authorName 作者名称
     * @return 评论数量
     */
    Result<Integer> countByAuthorName(String authorName);

    /**
     * 删除文章下的所有评论
     * @param postId 文章id
     * @return 删除的评论数量
     */
    Result<Integer> deleteByPostId(Long postId);
}
