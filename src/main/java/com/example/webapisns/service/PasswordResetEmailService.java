package com.example.webapisns.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
public class PasswordResetEmailService {
    private final JavaMailSender mailSender;
    private final String from;
    private final String baseUrl;

    public PasswordResetEmailService(
            JavaMailSender mailSender,
            @Value("${spring.mail.username}") String from,
            @Value("${app.password-reset.base-url:http://localhost:8080}") String baseUrl) {
        this.mailSender = mailSender;
        this.from = from;
        this.baseUrl = baseUrl;
    }
    public void sendResetLink(String email, String rawToken) {
        String link = baseUrl + "/reset-password.html?token=" +
                URLEncoder.encode(rawToken, StandardCharsets.UTF_8);
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(from);
        message.setTo(email);
        message.setSubject("パスワード再設定のお知らせ");
        message.setText("パスワード再設定の申請を受け付けました。\n\n" +
                "次のリンクから15分以内に新しいパスワードを設定してください。\n" +
                link + "\n\n" +
                "この申請に心当たりがない場合は、このメールを破棄してください。");
        mailSender.send(message);
    }
}
