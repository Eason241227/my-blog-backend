package com.myblog.backend.controller;

import com.myblog.backend.common.Result;
import com.myblog.backend.dto.CommentCreateDTO;
import com.myblog.backend.entity.Comment;
import com.myblog.backend.service.CommentService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {
    @Resource
    private CommentService commentService;

    @GetMapping("/{id}")
    public Result<Comment> findById(@PathVariable Long id) {
        return commentService.findById(id);
    }

    @GetMapping(params = "postId")
    public Result<List<Comment>> findByPostId(@RequestParam Long postId) {
        return commentService.findByPostId(postId);
    }

    @GetMapping(params = "authorName")
    public Result<List<Comment>> findByAuthorName(@RequestParam String authorName) {
        return commentService.findByAuthorName(authorName);
    }

    @GetMapping("/count/postId")
    public Result<Integer> countByPostId(@RequestParam Long postId) {
        return commentService.countByPostId(postId);
    }

    @GetMapping("/count/author")
    public Result<Integer> countByAuthorName(@RequestParam String authorName) {
        return commentService.countByAuthorName(authorName);
    }

    @PostMapping
    public Result<Comment> createComment(@RequestBody CommentCreateDTO commentCreateDTO) {
        return commentService.createComment(commentCreateDTO);
    }

    @DeleteMapping("/{id}")
    public Result<Integer> delete(@PathVariable Long id) {
        return commentService.delete(id);
    }

    @DeleteMapping(params = "postId")
    public Result<Integer> deleteByPostId(@RequestParam Long postId) {
        return commentService.deleteByPostId(postId);
    }
}
