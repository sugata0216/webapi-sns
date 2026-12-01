package com.example.webapisns.service;

import com.example.webapisns.dto.Post;
import com.example.webapisns.dto.User;
import com.example.webapisns.exception.PostNotFoundException;
import com.example.webapisns.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {
    private final PostRepository postRepository;
    private final UserService userService;

    public PostService(PostRepository postRepository, UserService userService) {
        this.postRepository = postRepository;
        this.userService = userService;
    }
    public List<Post> findAllByOrderByCreatedAtDesc() {
        return postRepository.findAllByOrderByCreatedAtDesc();
    }
    public Post savePost(Post request, String username) {
        validateContent(request.getContent());
        User author = userService.selectUserByUsername(username);
        if (author == null) throw new PostNotFoundException("ユーザーが見つかりません");
        Post post = new Post();
        post.setContent(request.getContent().trim());
        post.setUserId(author.getUserId());
        post.setAuthorUsername(author.getUsername());
        return postRepository.insertPost(post);
    }
    public Post findById(long id) {
        Post post = postRepository.findById(id);
        if (post == null) throw new PostNotFoundException("投稿が見つかりません");
        return post;
    }
    public Post update(Post request, long id, String username) {
        validateContent(request.getContent());
        Post post = findById(id);
        verifyOwner(post, username);
        post.setContent(request.getContent().trim());
        return postRepository.
    }
    public void deleteById(long id) {
        postRepository.deleteById(id);
    }
}
