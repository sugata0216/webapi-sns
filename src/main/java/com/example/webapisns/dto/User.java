package com.example.webapisns.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class User {
private long userId;
private String username;
private String password;
private String email;
private String phoneNumber;
private LocalDateTime createdAt;
}
