package com.example.webapisns.mapper;

import com.example.webapisns.dto.PasswordResetToken;
import org.apache.ibatis.annotations.*;

@Mapper
public interface PasswordResetMapper {
    @Insert("INSERT INTO password_reset_tokens(user_id, token_hash, expires_at, created_at) " +
            "VALUES (#{userId}, #{tokenHash}, #{expiresAt}, CURRENT_TIMESTAMP)")
    @Options(useGeneratedKeys = true, keyProperty = "tokenId", keyColumn = "token_id")
    int insert(PasswordResetToken token);
    @Select("SELECT token_id, user_id, token_hash, expires_at, used_at, created_at " +
            "FROM password_reset_tokens WHERE token_hash = #{tokenHash}")
    PasswordResetToken findByHash(String tokenHash);
    @Update("UPDATE password_reset_tokens SET userd_at = CURRENT_TIMESTAMP " +
            "WHERE token_id = #{tokenId} AND used_at IS NULL AND expires_at > CURRENT_TIMESTAMP")
    int markUsed(long tokenId);
    @Update("UPDATE password_reset_tokens SET used_at = CURRENT_TIMESTAMP " +
            "WHERE user_id = #{userId} AND used_at IS NULL")
    int invalidateUnusedForUser(long userId);
    @Delete("DELETE FROM password_reset_tokens " +
            "WHERE expires_at <= CURRENT_TIMESTAMP OR used_at IS NOT NULL")
    int deleteExpiredOrUsed();
}
