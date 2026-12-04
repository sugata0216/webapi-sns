package com.example.webapisns.mapper;

import com.example.webapisns.dto.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {
    @Select("SELECT user_id, username, password, email, phone_number,  created_at FROM users WHERE username = #{username}")
    User selectUserByUsername(String username);
    @Select("SELECT user_id, username, password, email, phone_number, created_at " +
            "FROM users WHERE username = #{identifier} " +
            "OR LOWER(email) = LOWER(#{identifier}) " +
            "OR phone_number = #{identifier} LIMIT 1")
    User selectUserByIdentifier(String identifier);
    @Insert("INSERT INTO users(username, password, email, phone_number, created_at) " +
            "VALUES (#{username}, #{password}, #{email}, #{phoneNumber}, CURRENT_TIMESTAMP)")
    @Options(useGeneratedKeys = true, keyProperty = "userId", keyColumn = "user_id")
    int insertUser(User user);
}
