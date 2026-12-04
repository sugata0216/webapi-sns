package com.example.webapisns.auth;

import com.example.webapisns.dto.LoginRequest;
import com.example.webapisns.dto.LoginResponse;
import com.example.webapisns.dto.RegisterRequest;
import com.example.webapisns.dto.User;
import com.example.webapisns.exception.LoginArgumentNotValidException;
import com.example.webapisns.exception.UserRegistrationException;
import com.example.webapisns.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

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
        if (request.getIdentifier() == null || request.getIdentifier().isBlank()) {
            throw new LoginArgumentNotValidException("username, phone number, or email is empty");
        }
        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new LoginArgumentNotValidException("password is empty");
        }
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getIdentifier().trim(),
                        request.getPassword()
                )
        );
        return new LoginResponse(jwtService.generateToken(authentication.getName()));
    }
    public LoginResponse register(RegisterRequest request) {
        if (request.getUsername() == null || !request.getUsername().matches("[A-Za-z0-9_]{3,30}")) {
            throw new UserRegistrationException("username must be 3 to 30 letters, digits, or underscores");
        }
        if (request.getPassword() == null || request.getPassword().length() < 8) {
            throw new UserRegistrationException("password must be at least 8 characters");
        }
        String username = request.getUsername().trim();
        String email = normalizeEmail(request.getEmail());
        String phoneNumber = normalizePhoneNumber(request.getPhoneNumber());
        if (email == null && phoneNumber == null) {
            throw new UserRegistrationException("email or phone number is required");
        }
        if (email != null && !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new UserRegistrationException("email address is invalid");
        }
        if (phoneNumber != null && !phoneNumber.matches("\\+?[0-9]{10,15}")) {
            throw new UserRegistrationException("phone number must contain 10 to 15 digits");
        }
        if (userRepository.selectUserByLoginIdentifier(username) != null ||
                (email != null && userRepository.selectUserByLoginIdentifier(email) != null) ||
                (phoneNumber != null && userRepository.selectUserByLoginIdentifier(phoneNumber) != null)) {
            throw new UserRegistrationException("username, email, or phone number already exists");
        }
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPhoneNumber(phoneNumber);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepository.insertUser(user);
        return new LoginResponse(jwtService.generateToken(username));
    }
    private String normalizeEmail(String email) {
        if (email == null || email.isBlank()) return null;
        return email.trim().toLowerCase(Locale.ROOT);
    }
    private String normalizePhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isBlank()) return null;
        return phoneNumber.trim().replaceAll("[\\s()-]", "");
    }
}
