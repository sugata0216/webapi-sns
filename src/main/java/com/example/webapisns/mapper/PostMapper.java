package com.example.webapisns.mapper;

import com.example.webapisns.dto.Post;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PostMapper {
    @Select("SELECT p.post_id, p.content, p.user_id, u.username AS author_username, p.created_at" +
            "FROM posts p JOIN users u ON p.user_id = u.user_id ORDER BY p.created_at DESC")
    List<Post> findAll();
    @Insert("INSERT INTO posts (content, user_id) VALUES (#{content}, #{userId})")
    @Options(useGeneratedKeys = true, keyProperty = "postId", keyColumn = "post_id")
    int insert(Post post);
    @Select("SELECT p.post_id, p.content, p.user_id, u.username AS author_username, p.created_at" +
            "FROM posts p JOIN users u ON p.user_id = u.user_id WHERE p.post_id = #{postId}")
    Post findById(long postId);
    @Delete("DELETE FROM posts WHERE post_id = #{postId}")
    int delete(long postId);
    @Update("UPDATE posts SET content = #{content} WHERE post_id = #{postId}")
    int update(Post post);
}
