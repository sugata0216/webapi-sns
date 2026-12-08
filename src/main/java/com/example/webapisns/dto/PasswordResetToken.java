package com.example.webapisns.dto;

import lombok.Data;

import java.time.OffsetDateTime;
@Data
public class PasswordResetToken {
    private long tokenId;
    private long userId;
    private String tokenHash;
    private OffsetDateTime expiresAt;
    private OffsetDateTime usedAt;
    private OffsetDateTime createdAt;
}
