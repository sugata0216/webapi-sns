package com.example.webapisns.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Post {
    private long postId;
    private String content;
    private long userId;
    private String authorUsername;
    private LocalDateTime createdAt;
}
