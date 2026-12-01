package com.example.webapisns.exception.handler;

import com.example.webapisns.exception.*;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(PostNotFoundException.class)
    public ResponseEntity<String> postNotFound(PostNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
    @ExceptionHandler(PostArgumentNotValidException.class)
    public ResponseEntity<String> invalidPost(PostArgumentNotValidException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
    @ExceptionHandler(PostAccessDeniedException.class)
    public ResponseEntity<String> postAccessDenied(PostAccessDeniedException e) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
    }
    @ExceptionHandler(LoginArgumentNotValidException.class)
    public ResponseEntity<String> invalidLogin(LoginArgumentNotValidException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
    @ExceptionHandler(UserRegistrationException.class)
    public ResponseEntity<Map<String, String>> invalidRegistration(UserRegistrationException e) {
        HttpStatus status = e.getMessage().contains("already exists") ? HttpStatus.CONFLICT : HttpStatus.BAD_REQUEST;
        return ResponseEntity.status(status).body(Map.of("error", "UserRegistration", "message", e.getMessage()));
    }
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Map<String, String>> badCredentials() {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "BadCredentials", "message", "Invalid username or password"));
    }
    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<Map<String, String>> expiredJwt() {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "TokenExpired", "message", "JWT token has expired"));
    }
    @ExceptionHandler(SignatureException.class)
    public ResponseEntity<Map<String, String>> invalidSignature() {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Invalid Signature", "message", "JWT signature is invalid"));
    }
    @ExceptionHandler(MalformedJwtException.class)
    public ResponseEntity<Map<String, String>> malformedJwt() {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "MalformedToken", "message", "JWT Token is malformed"));
    }
    @ExceptionHandler(JwtException.class)
    public ResponseEntity<Map<String, String>> invalidJwt() {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "InvalidToken", "message", "JWT Token is invalid"));
    }
}
