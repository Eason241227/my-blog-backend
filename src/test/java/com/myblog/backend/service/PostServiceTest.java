package com.myblog.backend.service;

import com.myblog.backend.common.Result;
import com.myblog.backend.dto.PostCreateDTO;
import com.myblog.backend.entity.Post;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class PostServiceTest {
    @Resource
    private PostService postService;

    /**
     * 查询所有文章
     */
    @Test
    public void testFindAll() {
        Result<List<Post>> result = postService.findAll();
        assertNotNull(result);
        assertTrue(result.isSuccess());
        assertNotNull(result.getData());
    }

    /**
     * 根据作者id查询文章
     */
    @Test
    public void testFindByAuthorId() {
        PostCreateDTO post = new PostCreateDTO(777L, "test03", "业务层测试");
        Result<Post> post1 = postService.createPost(post);
        // 断言 创建成功
        assertNotNull(post1);
        assertTrue(post1.isSuccess());
        assertNotNull(post1.getData());
        assertEquals(777L, post1.getData().getAuthorId());
        // 获取创建的文章的作者id
        Long authorId = post1.getData().getAuthorId();
        Result<List<Post>> result = postService.findByAuthorId(authorId);
        // 断言 查询成功
        assertNotNull(result);
        assertTrue(result.isSuccess());
        assertNotNull(result.getData());
        assertEquals(authorId, result.getData().get(0).getAuthorId());
        // 删除文章
        Result<Integer> deleteResult = postService.delete(post1.getData().getId());
        // 断言 删除成功
        assertNotNull(deleteResult);
        assertTrue(deleteResult.isSuccess());
        assertEquals(1, deleteResult.getData());
    }

    /**
     * 根据文章id查询文章
     */
    @Test
    public void testFindById() {
        PostCreateDTO post = new PostCreateDTO(888L, "test02", "业务层测试");
        Result<Post> post1 = postService.createPost(post);
        // 断言 创建成功
        assertNotNull(post1);
        assertTrue(post1.isSuccess());
        assertNotNull(post1.getData());
        // 获取创建的文章id
        Long postId = post1.getData().getId();
        Result<Post> result = postService.findById(postId);
        // 断言 查询成功
        assertNotNull(result);
        assertTrue(result.isSuccess());
        assertNotNull(result.getData());
        assertEquals(postId, result.getData().getId());
        // 删除文章
        Result<Integer> deleteResult = postService.delete(postId);
        // 断言 删除成功
        assertNotNull(deleteResult);
        assertTrue(deleteResult.isSuccess());
        assertEquals(1, deleteResult.getData());
    }

    /**
     * 创建文章
     */
    @Test
    public void testCreatePost() {
        Result<Post> successResult = postService.createPost(new PostCreateDTO(3L, "test04", "业务层测试"));
        // 断言
        assertNotNull(successResult);
        assertTrue(successResult.isSuccess());
        assertNotNull(successResult.getData());
        assertEquals(3L, successResult.getData().getAuthorId());
    }

    /**
     * 删除文章
     */
    @Test
    public void testDelete() {
        PostCreateDTO post = new PostCreateDTO(99L, "test05", "业务层测试");
        Result<Post> post1 = postService.createPost(post);
        // 断言
        assertNotNull(post1);
        assertTrue(post1.isSuccess());
        assertNotNull(post1.getData());
        assertEquals(99L, post1.getData().getAuthorId());
        // 获取创建的文章id
        Long postId = post1.getData().getId();
        Result<Integer> deleteResult = postService.delete(postId);
        // 断言 删除成功
        assertNotNull(deleteResult);
        assertTrue(deleteResult.isSuccess());
        assertEquals(1, deleteResult.getData());
    }
}
