package com.example.webapisns.service;

import com.example.webapisns.dto.PasswordResetToken;
import com.example.webapisns.dto.User;
import com.example.webapisns.exception.PasswordResetException;
import com.example.webapisns.repository.PasswordResetRepository;
import com.example.webapisns.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.MailException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Base64;
import java.util.HexFormat;
import java.util.Locale;
@Service
public class PasswordResetService {
    private static final Logger log = LoggerFactory.getLogger(PasswordResetService.class);
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final int TOKEN_BYTES = 32;
    private static final long TOKEN_LIFETIME_MINUTES = 15;
    private final UserRepository userRepository;
    private final PasswordResetRepository passwordResetRepository;
    private final PasswordResetEmailService emailService;
    private final PasswordEncoder passwordEncoder;


    public PasswordResetService(UserRepository userRepository, PasswordResetRepository passwordResetRepository, PasswordResetEmailService emailService, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordResetRepository = passwordResetRepository;
        this.emailService = emailService;
        this.passwordEncoder = passwordEncoder;
    }
    public void requestReset(String email) {
        if (email == null || email.isBlank()) return;
        String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);
        User user = userRepository.selectUserByEmail(normalizedEmail);
        if (user == null) return;
        passwordResetRepository.deleteExpiredOrUsed();
        passwordResetRepository.invalidateUnusedForUser(user.getUserId());
        byte[] randomBytes = new byte[TOKEN_BYTES];
        SECURE_RANDOM.nextBytes(randomBytes);
        String rawToken = Base64.getUrlEncoder().withoutPadding().encodeToString(randomBytes);
        PasswordResetToken token = new PasswordResetToken();
        token.setUserId(user.getUserId());
        token.setTokenHash(sha256(rawToken));
        token.setExpiresAt(OffsetDateTime.now(ZoneOffset.UTC).plusMinutes(TOKEN_LIFETIME_MINUTES));
        passwordResetRepository.insert(token);
        try {
            emailService.sendResetLink(normalizedEmail, rawToken);
        } catch (MailException e) {
            passwordResetRepository.invalidateUnusedForUser(user.getUserId());
            log.warn("Password reset email could not be sent");
        }
    }
    public void resetPassword(String rawToken, String newPassword) {
        if (rawToken == null || rawToken.isBlank() || newPassword == null || newPassword.length() < 8) {
            throw new PasswordResetException("トークン又は新しいパスワードが正しくありません");
        }
        PasswordResetToken token = passwordResetRepository.findByHash(sha256(rawToken));
        OffsetDateTime now = OffsetDateTime.now(ZoneOffset.UTC);
        if (token == null || token.getUsedAt() != null || !token.getExpiresAt().isAfter(now)) {
            throw new PasswordResetException("再設定リンクが無効か、有効期限が切れています");
        }
        if (!passwordResetRepository.markUsed(token.getTokenId())) {
            throw new PasswordResetException("再設定リンクが無効か、既に使用されています");
        }
        if (userRepository.updatePassword(token.getUserId(), passwordEncoder.encode(newPassword)) != 1) {
            throw new PasswordResetException("ユーザーが見つかりません");
        }
        passwordResetRepository.invalidateUnusedForUser(token.getUserId());
    }
    private String sha256(String value) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (Exception e) {
            throw new IllegalStateException("Could not hash password reset token", e);
        }
    }
}
