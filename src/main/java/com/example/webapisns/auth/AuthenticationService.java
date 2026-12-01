package com.example.webapisns.auth;

import com.example.webapisns.dto.LoginRequest;
import com.example.webapisns.dto.LoginResponse;
import com.example.webapisns.dto.RegisterRequest;
import com.example.webapisns.exception.LoginArgumentNotValidException;
import com.example.webapisns.exception.UserRegistrationException;
import com.example.webapisns.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthenticationService(AuthenticationManager authenticationManager, JwtService jwtService, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    public LoginResponse authentication(LoginRequest request) {
        if (request.getUsername() == null || request.getUsername().isBlank()) throw new LoginArgumentNotValidException("username is empty");
        if (request.getPassword() == null || request.getPassword().isBlank()) throw new LoginArgumentNotValidException("password is empty");
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        return new LoginResponse(jwtService.generateToken(request.getUsername()));
    }
    public LoginResponse register(RegisterRequest request) {
        if (request.getUsername() == null || !request.getUsername().matches("[A-Za-z0-9_]{3,30}")) throw new UserRegistrationException("username must be 3 to 30 letters, digits, or underscores");
        if (request.getPassword() == null || request.getPassword().length() < 8) throw new UserRegistrationException("password must be at least 8 characters");
        if (userRepository.selectUserByUsername(request.getUsername()) != null) throw new UserRegistrationException("username already exists");
        userRepository.insertUser(request.getUsername(), passwordEncoder.encode(request.getPassword()));
        return new LoginResponse(jwtService.generateToken(request.getUsername()));
    }
}
