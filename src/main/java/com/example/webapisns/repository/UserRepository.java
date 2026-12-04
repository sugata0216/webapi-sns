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
    public User selectUserByLoginIdentifier(String identifier) {
        return userMapper.selectUserByIdentifier(identifier);
    }
    public void insertUser(User user) {
        userMapper.insertUser(user);
    }
    public void insertUser(String username, String encodedPassword) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(encodedPassword);
        userMapper.insertUser(user);
    }
}
