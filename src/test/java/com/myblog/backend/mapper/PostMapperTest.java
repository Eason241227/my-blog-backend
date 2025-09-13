package com.myblog.backend.mapper;

import com.myblog.backend.entity.Post;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Transactional
public class PostMapperTest {
    @Resource
    private PostMapper postMapper;

    /**
     * 查询所有文章
     */
    @Test
    public void testFindAll() {
        List<Post> posts = postMapper.findAll();
        assertNotNull(posts);
    }

    /**
     * 根据作者id查询文章
     */
    @Test
    public void testFindByAuthorId() {
        Post post = new Post(99L, 666L, "test02", "这也是一篇用于测试的文章");
        int insert = postMapper.insert(post);
        // 断言 插入成功
        assertEquals(1, insert);
        // 获取插入文章的作者id
        Long authorId = post.getAuthorId();
        List<Post> posts = postMapper.findByAuthorId(authorId);
        // 断言 查询成功
        assertNotNull(posts);
        assertEquals(authorId, posts.get(0).getAuthorId());
        // 删除文章
        int delete = postMapper.delete(post.getId());
        // 断言 删除成功
        assertEquals(1, delete);
        assertEquals(0, postMapper.findByAuthorId(authorId).size());
    }

    /**
     * 根据文章id查询文章
     */
    @Test
    public void testFindById() {
        Post post = new Post(7L, 88L, "test01", "这是一篇用于测试的文章");
        int insert = postMapper.insert(post);
        // 断言 插入成功
        assertEquals(1, insert);
        // 获取插入文章的id
        Long id = post.getId();
        Post post1 = postMapper.findById(id);
        // 断言 查询成功
        assertNotNull(post);
        assertEquals(id, post.getId());
        // 删除文章
        int delete = postMapper.delete(id);
        // 断言 删除成功
        assertEquals(1, delete);
    }

    /**
     * 新增文章
     */
    @Test
    public void testInsert() {
        Post post = new Post();
        post.setAuthorId(6L);
        post.setTitle("test03");
        post.setContent("这还是一篇用于测试的文章");
        post.setCreateTime(LocalDateTime.now());
        int rows = postMapper.insert(post);
        assertEquals(1, rows);
        assertNotNull(post.getId());
    }

    /**
     * 删除文章
     */
    @Test
    public void testDelete() {
        Post post = new Post(6L, 9L, "test00", "这还是一篇用于测试的文章");
        int insert = postMapper.insert(post);
        // 断言 插入成功
        assertEquals(1, insert);
        // 获取插入文章的id
        Long id = post.getId();
        int rows = postMapper.delete(id);
        // 断言 删除成功
        assertEquals(1, rows);
    }
}
