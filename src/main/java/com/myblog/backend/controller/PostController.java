package com.myblog.backend.controller;

import com.myblog.backend.common.Result;
import com.myblog.backend.dto.PostCreateDTO;
import com.myblog.backend.entity.Post;
import com.myblog.backend.service.PostService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    @Resource
    private PostService postService;

    @GetMapping
    public Result<List<Post>> findAll() {
        return postService.findAll();
    }

    @GetMapping(params = "authorId")
    public Result<List<Post>> findByAuthorId(@RequestParam Long authorId) {
        return postService.findByAuthorId(authorId);
    }

    @GetMapping("/{id}")
    public Result<Post> findById(@PathVariable Long id) {
        return postService.findById(id);
    }

    @PostMapping
    public Result<Post> createPost(@RequestBody PostCreateDTO  postCreateDTO) {
        return postService.createPost(postCreateDTO);
    }

    @DeleteMapping("/{id}")
    public Result<Integer> delete(@PathVariable Long id) {
        return postService.delete(id);
    }
}
