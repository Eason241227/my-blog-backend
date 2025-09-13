package com.myblog.backend.service.impl;

import com.myblog.backend.common.Result;
import com.myblog.backend.common.ServiceResultEnum;
import com.myblog.backend.dto.CommentCreateDTO;
import com.myblog.backend.entity.Comment;
import com.myblog.backend.mapper.CommentMapper;
import com.myblog.backend.service.CommentService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {
    @Resource
    private CommentMapper commentMapper;

    /**
     * 根据id查询评论
     * @param id 评论id
     * @return 评论对象
     */
    @Override
    public Result<Comment> findById(Long id) {
        Comment comment = commentMapper.findById(id);
        if (comment != null) {
            return Result.success(comment);
        }
        return Result.failure(ServiceResultEnum.COMMENT_NOT_FOUND.getResultCode(),
                            ServiceResultEnum.COMMENT_NOT_FOUND.getResult());
    }

    /**
     * 根据文章id查询评论列表
     * @param postId 文章id
     * @return 评论列表
     */
    @Override
    public Result<List<Comment>> findByPostId(Long postId) {
        List<Comment> comments = commentMapper.findByPostId(postId);
        return Result.success(comments);
    }

    /**
     * 根据文章id查询评论数量
     * @param postId 文章id
     * @return 评论数量
     */
    @Override
    public Result<Integer> countByPostId(Long postId) {
        int count = commentMapper.countByPostId(postId);
        return Result.success(count);
    }

    /**
     * 创建评论
     * @param commentCreateDTO 评论创建对象
     * @return 创建的评论对象
     */
    @Override
    public Result<Comment> createComment(CommentCreateDTO commentCreateDTO) {
        Comment comment = new Comment(commentCreateDTO.getPostId(),
                                    commentCreateDTO.getAuthorName(),
                                    commentCreateDTO.getEmail(),
                                    commentCreateDTO.getContent());
        int insert = this.insert(comment);
        if (insert > 0) {
            return Result.success(comment);
        }
        return Result.failure(ServiceResultEnum.COMMENT_CREATE_FAILED.getResultCode(),
                            ServiceResultEnum.COMMENT_CREATE_FAILED.getResult());
    }
    /**
     * 插入评论
     * @param comment 评论
     * @return 插入的评论数量
     */
    private int insert(Comment comment){
        return commentMapper.insert(comment);
    }

    /**
     * 删除评论
     * @param id 评论id
     * @return 删除的评论数量
     */
    @Override
    public Result<Integer> delete(Long id) {
        int delete = commentMapper.delete(id);
        if (delete > 0) {
            return Result.success(delete);
        }
        return Result.failure(ServiceResultEnum.COMMENT_DELETE_FAILED.getResultCode(),
                            ServiceResultEnum.COMMENT_DELETE_FAILED.getResult());
    }

    /**
     * 根据作者名称查询评论列表
     * @param authorName 作者名称
     * @return 评论列表
     */
    @Override
    public Result<List<Comment>> findByAuthorName(String authorName) {
        List<Comment> comments = commentMapper.findByAuthorName(authorName);
        return Result.success(comments);
    }

    /**
     * 根据作者名称查询评论数量
     * @param authorName 作者名称
     * @return 评论数量
     */
    @Override
    public Result<Integer> countByAuthorName(String authorName) {
        int count = commentMapper.countByAuthorName(authorName);
        return Result.success(count);
    }

    /**
     * 根据文章id删除评论
     * @param postId 文章id
     * @return 删除的评论数量
     */
    @Override
    public Result<Integer> deleteByPostId(Long postId) {
        int delete = commentMapper.deleteByPostId(postId);
        if (delete > 0) {
            return Result.success(delete);
        }
        return Result.failure(ServiceResultEnum.COMMENT_DELETE_FAILED.getResultCode(),
                            ServiceResultEnum.COMMENT_DELETE_FAILED.getResult());
    }
}
