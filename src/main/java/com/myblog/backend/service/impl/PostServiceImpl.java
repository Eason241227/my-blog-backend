package com.myblog.backend.service.impl;

import com.myblog.backend.common.Result;
import com.myblog.backend.common.ServiceResultEnum;
import com.myblog.backend.dto.PostCreateDTO;
import com.myblog.backend.entity.Post;
import com.myblog.backend.mapper.PostMapper;
import com.myblog.backend.service.PostService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PostServiceImpl implements PostService {
    @Resource
    private PostMapper postMapper;


    @Override
    public Result<List<Post>> findAll() {
        List<Post> posts = postMapper.findAll();
        return Result.success(posts);
    }

    @Override
    public Result<List<Post>> findByAuthorId(Long authorId) {
        List<Post> posts = postMapper.findByAuthorId(authorId);
        return Result.success(posts);
    }

    @Override
    public Result<Post> findById(Long postId) {
        Post post = postMapper.findById(postId);
        if (post != null) {
            return Result.success(post);
        }
        return Result.failure(ServiceResultEnum.POST_NOT_FOUND.getResultCode(),
                            ServiceResultEnum.POST_NOT_FOUND.getResult());
    }

    @Override
    public Result<Post> createPost(PostCreateDTO postCreateDTO) {
        Post post = new Post(postCreateDTO.getId(),
                postCreateDTO.getAuthorId(),
                postCreateDTO.getTitle(),
                postCreateDTO.getContent());
        int rows = this.insert(post);
        if (rows > 0) {
            return Result.success(post);
        }
        return Result.failure(ServiceResultEnum.POST_INSERT_FAILED.getResultCode(),
                            ServiceResultEnum.POST_INSERT_FAILED.getResult());
    }

    private int insert(Post post) {
        return postMapper.insert(post);
    }

    @Override
    public Result<Integer> delete(Long postId) {
        int delete = postMapper.delete(postId);
        if (delete > 0) {
            return Result.success(delete);
        }
        return Result.failure(ServiceResultEnum.POST_DELETE_FAILED.getResultCode(),
                            ServiceResultEnum.POST_DELETE_FAILED.getResult());
    }


}
