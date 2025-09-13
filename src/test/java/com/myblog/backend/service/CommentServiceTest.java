package com.myblog.backend.service;

import com.myblog.backend.common.Result;
import com.myblog.backend.dto.CommentCreateDTO;
import com.myblog.backend.entity.Comment;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import javax.swing.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class CommentServiceTest {
    @Resource
    private CommentService commentService;

    /**
     * 测试通过id查询评论
     */
    @Test
    public void testFindById() {
        Result<Comment> comment = commentService.createComment(new CommentCreateDTO(222L, 333L, "test01", "评论A"));
        Long id = comment.getData().getId();
        Result<Comment> result = commentService.findById(id);
        // 断言结果
        assertNotNull(result);
        Result<Integer> delete = commentService.delete(id);
        System.err.println(delete);
        // 断言结果
        assertEquals(200, delete.getResultCode());
        Result<Comment> result1 = commentService.findById(id);
        // 断言结果
        assertEquals(404, result1.getResultCode());
    }

    /**
     * 测试通过postId查询评论
     */
    @Test
    public void testFindByPostId() {
        commentService.createComment(new CommentCreateDTO( 333L, "test01", "评论A"));
        commentService.createComment(new CommentCreateDTO( 333L, "test01", "评论B"));
        commentService.createComment(new CommentCreateDTO( 333L, "test01", "评论C"));
        Result<List<Comment>> result = commentService.findByPostId(333L);
        // 断言结果
        assertEquals(3, result.getData().size());
        Result<Integer> delete = commentService.deleteByPostId(333L);
        // 断言结果
        assertEquals(3, delete.getData());
        Result<List<Comment>> result1 = commentService.findByPostId(333L);
        // 断言结果
        assertEquals(0, result1.getData().size());
    }

    /**
     * 测试通过postId查询评论数量
     */
    @Test
    public void testCountByPostId() {
        commentService.createComment(new CommentCreateDTO( 333L, "test01", "评论A"));
        commentService.createComment(new CommentCreateDTO( 333L, "test01", "评论B"));
        commentService.createComment(new CommentCreateDTO( 333L, "test01", "评论C"));
        Result<Integer> result = commentService.countByPostId(333L);
        // 断言结果
        assertEquals(3, result.getData());
        Result<Integer> delete = commentService.deleteByPostId(333L);
        // 断言结果
        assertEquals(3, delete.getData());
    }

    /**
     * 测试创建评论
     */
    @Test
    public void testCreateComment() {
        Result<Comment> result = commentService.createComment(new CommentCreateDTO( 333L, "test01", "评论A"));
        long id = result.getData().getId();
        // 断言结果
        assertEquals(200, result.getResultCode());
        Result<Integer> delete = commentService.delete(id);
        // 断言结果
        assertEquals(200, delete.getResultCode());
    }

    /**
     * 测试删除评论
     */
    @Test
    public void testDelete() {
        Result<Comment> result = commentService.createComment(new CommentCreateDTO( 333L, "test01", "评论A"));
        long id = result.getData().getId();
        Result<Integer> delete = commentService.delete(id);
        // 断言结果
        assertEquals(200, delete.getResultCode());
    }

    /**
     * 测试通过postId删除评论
     */
    @Test
    public void testDeleteByPostId() {
        commentService.createComment(new CommentCreateDTO( 333L, "test01", "评论A"));
        commentService.createComment(new CommentCreateDTO( 333L, "test01", "评论B"));
        commentService.createComment(new CommentCreateDTO( 333L, "test01", "评论C"));
        Result<Integer> delete = commentService.deleteByPostId(333L);
        // 断言结果
        assertEquals(3, delete.getData());
    }

    /**
     * 测试通过作者名称查询评论
     */
    @Test
    public void testFindByAuthorName() {
        commentService.createComment(new CommentCreateDTO( 111L, "test02", "评论A"));
        commentService.createComment(new CommentCreateDTO( 111L, "test02", "评论B"));
        commentService.createComment(new CommentCreateDTO( 111L, "test02", "评论C"));
        Result<List<Comment>> result = commentService.findByAuthorName("test02");
        // 断言结果
        assertEquals(3, result.getData().size());
        Result<Integer> delete = commentService.deleteByPostId(111L);
        // 断言结果
        assertEquals(3, delete.getData());
    }

    /**
     * 测试通过作者名称查询评论数量
     */
    @Test
    public void testCountByAuthorName() {
        commentService.createComment(new CommentCreateDTO( 777L, "test03", "评论A"));
        commentService.createComment(new CommentCreateDTO( 777L, "test03", "评论B"));
        commentService.createComment(new CommentCreateDTO( 777L, "test03", "评论C"));
        Result<Integer> result = commentService.countByAuthorName("test03");
        // 断言结果
        assertEquals(3, result.getData());
        Result<Integer> delete = commentService.deleteByPostId(777L);
        // 断言结果
        assertEquals(3, delete.getData());
    }
}
