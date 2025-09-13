package com.myblog.backend.mapper;

import com.myblog.backend.entity.Comment;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class CommentMapperTest {
    @Resource
    private CommentMapper commentMapper;

    /**
     * 测试根据文章id查询评论
     */
    @Test
    public void testFindByPostId() {
        commentMapper.insert(new Comment(666L, "张三", "评论A"));
        commentMapper.insert(new Comment(666L, "李四", "评论B"));
        commentMapper.insert(new Comment(666L, "王五", "评论C"));
        List<Comment> comments = commentMapper.findByPostId(666L);
        // 断言 查询成功
        assertEquals(3,comments.size());
        // 断言 当前id是666
        assertEquals(666L,comments.get(0).getPostId());
        int delete = commentMapper.deleteByPostId(666L);
        // 断言 删除成功
        assertEquals(3,delete);
        List<Comment> deleted = commentMapper.findByPostId(666L);
        // 断言 该id的评论已删除
        assertEquals(0,deleted.size());
    }

    /**
     * 测试根据文章id查询评论数
     */
    @Test
    public void testCountByPostId() {
        Long testPostId = 999L;
        commentMapper.insert(new Comment(testPostId, "张三", "评论A"));
        commentMapper.insert(new Comment(testPostId, "李四", "评论B"));
        commentMapper.insert(new Comment(testPostId, "王五", "评论C"));
        // 断言
        assertEquals(3,commentMapper.countByPostId(testPostId));
        // 测试不存在的id
        int zeroCount = commentMapper.countByPostId(888L);
        // 断言
        assertEquals(0,zeroCount);
    }

    /**
     * 测试插入评论
     */
    @Test
    public void testInsert() {
        int rows = commentMapper.insert(new Comment(1L, "admin", "这是第一条评论"));
        // 断言
        assertEquals(1,rows);
    }

    /**
     * 测试删除评论
     */
    @Test
    public void testDelete() {
        Comment target = new Comment(100L, "即将被删除", "---");
        int insert = commentMapper.insert(target);
        // 确保id已拿到
        Long id = target.getId();
        // 断言 id不为空
        assertNotNull(id);
        // 删除该评论
        int delete = commentMapper.delete(id);
        // 断言 删除成功
        assertEquals(1,delete);
        // 断言 删除后该评论不存在
        Comment deleted = commentMapper.findById(id);
        assertNull(deleted);
    }

    /**
     * 测试根据作者name查询评论
     */
    @Test
    public void testFindByAuthorName() {
        commentMapper.insert(new Comment(999L, "test00", "评论A"));
        commentMapper.insert(new Comment(999L, "test00", "评论B"));
        commentMapper.insert(new Comment(999L, "test00", "评论C"));
        List<Comment> comments = commentMapper.findByAuthorName("test00");
        // 断言 查询成功
        assertEquals(3,comments.size());
        // 断言 当前authorName是test00
        assertEquals("test00",comments.get(0).getAuthorName());
        int delete = commentMapper.deleteByPostId(999L);
        // 断言 删除成功
        assertEquals(3,delete);
        List<Comment> deleted = commentMapper.findByPostId(999L);
        // 断言 该id的评论已删除
        assertEquals(0,deleted.size());
    }

    /**
     * 测试根据作者name查询评论数
     */
    @Test
    public void testCountByAuthorName() {
        commentMapper.insert(new Comment(888L, "manager", "评论A"));
        commentMapper.insert(new Comment(888L, "manager", "评论B"));
        commentMapper.insert(new Comment(888L, "manager", "评论C"));
        commentMapper.countByAuthorName("manager");
        // 断言 查询成功
        assertEquals(3,commentMapper.countByAuthorName("manager"));
        int delete = commentMapper.deleteByPostId(888L);
        // 断言 删除成功
        assertEquals(3,delete);
        List<Comment> deleted = commentMapper.findByPostId(888L);
        // 断言 该id的评论已删除
        assertEquals(0,deleted.size());
    }
}
