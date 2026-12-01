package com.example.webapisns.service;

import com.example.webapisns.dto.User;
import com.example.webapisns.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public User selectUserByUsername(String username) {
        return userRepository.selectUserByUsername(username);
    }
    public void insertUser(String username, String encodedPassword) {
        userRepository.insertUser(username, encodedPassword);
    }
}
