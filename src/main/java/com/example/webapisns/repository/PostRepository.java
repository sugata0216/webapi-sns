package com.example.webapisns.repository;

import com.example.webapisns.dto.Post;
import com.example.webapisns.mapper.PostMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PostRepository {
    private final PostMapper postMapper;

    public PostRepository(PostMapper postMapper) {
        this.postMapper = postMapper;
    }
    public List<Post> findAllByOrderByCreatedAtDesc() {
        return postMapper.findAll();
    }
    public Post findById(long id) {
        return postMapper.findById(id);
    }
    public Post insertPost(Post post) {
        postMapper.insert(post);
        return postMapper.findById(post.getPostId());
    }
    public void deleteById(long id) {
        postMapper.delete(id);
    }
    public Post update(Post post) {
        postMapper.update(post);
        return postMapper.findById(post.getPostId());
    }
}
