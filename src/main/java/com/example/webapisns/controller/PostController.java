package com.example.webapisns.controller;

import com.example.webapisns.dto.Post;
import com.example.webapisns.service.PostService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }
    @GetMapping
    public ResponseEntity<List<Post>> findAllPosts() {
        return ResponseEntity.ok(postService.findAllByOrderByCreatedAtDesc());
    }
    @PostMapping
    public ResponseEntity<Post> savePost(@RequestBody Post post,
                                         Authentication auth,
                                         UriComponentsBuilder uriBuilder) {
        Post createdPost = postService.savePost(post, auth.getName());
        URI location = uriBuilder.path("/api/posts/{id}").buildAndExpand(createdPost.getPostId()).toUri();
        return ResponseEntity.created(location).body(createdPost);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Post> findById(@PathVariable long id) {
        return ResponseEntity.ok(postService.findById(id));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id, Authentication auth) {
        postService.deleteById(id, auth.getName());
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<Post> update(@PathVariable long id, @RequestBody Post post, Authentication auth) {
        return ResponseEntity.ok(postService.update(post, id, auth.getName()));
    }
}
