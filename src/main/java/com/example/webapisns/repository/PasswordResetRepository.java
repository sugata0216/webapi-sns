package com.example.webapisns.repository;

import com.example.webapisns.dto.PasswordResetToken;
import com.example.webapisns.mapper.PasswordResetMapper;
import org.springframework.stereotype.Repository;

@Repository
public class PasswordResetRepository {
    private final PasswordResetMapper passwordResetMapper;

    public PasswordResetRepository(PasswordResetMapper passwordResetMapper) {
        this.passwordResetMapper = passwordResetMapper;
    }
    public void insert(PasswordResetToken token) {
        passwordResetMapper.insert(token);
    }
    public PasswordResetToken findByHash(String tokenHash) {
        return passwordResetMapper.findByHash(tokenHash);
    }
    public boolean markUsed(long tokenId) {
        return passwordResetMapper.markUsed(tokenId) == 1;
    }
    public void invalidateUnusedForUser(long userId) {
        passwordResetMapper.invalidateUnusedForUser(userId);
    }
    public void deleteExpiredOrUsed() {
        passwordResetMapper.deleteExpiredOrUsed();
    }
}
