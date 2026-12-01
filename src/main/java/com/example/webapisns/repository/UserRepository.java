package com.example.webapisns.repository;

import com.example.webapisns.dto.User;
import com.example.webapisns.mapper.UserMapper;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
    private final UserMapper userMapper;

    public UserRepository(UserMapper userMapper) {
        this.userMapper = userMapper;
    }
    public User selectUserByUsername(String username) {
        return userMapper.selectUserByUsername(username);
    }
    public void insertUser(String username, String encodedPassword) {
        userMapper.insertUser(username, encodedPassword);
    }
}
