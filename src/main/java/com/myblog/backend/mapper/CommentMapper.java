package com.myblog.backend.mapper;

import com.myblog.backend.entity.Comment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CommentMapper {

    /**
     * 根据id获取评论
     * @param id 评论id
     */
    Comment findById(@Param("id") Long id);

    /**
     * 根据文章id获取评论
     * @param postId 文章id
     * @return 评论列表
     */
    List<Comment> findByPostId(@Param("postId") Long postId);

    /**
     * 获取指定文章的评论数量
     * @param postId 文章id
     * @return 评论数量
     */
    int countByPostId(@Param("postId") Long postId);

    /**
     * 添加评论
     * @param comment 评论
     * @return 受影响的行数
     */
    int insert(Comment comment);

    /**
     * 删除评论
     * @param id 评论id
     * @return 删除的行数
     */
    int delete(@Param("id") Long id);

    /**
     * 删除指定文章的评论
     * @param postId 文章id
     * @return 删除的行数
     */
    int deleteByPostId(@Param("postId") Long postId);

    /**
     * 获取指定作者的评论
     * @param authorName 作者名
     * @return 评论列表
     */
    List<Comment> findByAuthorName(@Param("authorName") String authorName);

    /**
     * 获取指定作者的评论数量
     * @param authorName 作者名
     * @return 评论条数
     */
    int countByAuthorName(@Param("authorName") String authorName);
}
