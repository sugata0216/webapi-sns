package com.example.webapisns.controller;

import com.example.webapisns.dto.PasswordResetConfirmRequest;
import com.example.webapisns.dto.PasswordResetRequest;
import com.example.webapisns.service.PasswordResetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth/password-reset")
public class PasswordResetController {
    private final PasswordResetService passwordResetService;

    public PasswordResetController(PasswordResetService passwordResetService) {
        this.passwordResetService = passwordResetService;
    }
    @PostMapping("/request")
    public ResponseEntity<Map<String, String>> request(@RequestBody PasswordResetRequest request) {
        passwordResetService.requestReset(request.getEmail());
        return ResponseEntity.ok(Map.of(
                "message", "登録済みのメールアドレスの場合、再設定リンクを送信しました。"
        ));
    }
    @PostMapping("/confirm")
    public ResponseEntity<Map<String, String>> confirm(@RequestBody PasswordResetConfirmRequest request) {
        passwordResetService.resetPassword(request.getToken(), request.getNewPassword());
        return ResponseEntity.ok(Map.of("message", "パスワードを変更しました。"));
    }
}
