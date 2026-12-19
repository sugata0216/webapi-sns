package com.example.webapisns.controller;

import com.example.webapisns.auth.AuthenticationService;
import com.example.webapisns.dto.LoginRequest;
import com.example.webapisns.dto.LoginResponse;
import com.example.webapisns.dto.RegisterRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }
}
