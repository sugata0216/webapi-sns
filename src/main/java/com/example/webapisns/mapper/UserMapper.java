package com.example.webapisns.mapper;

import com.example.webapisns.dto.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {
    @Select("SELECT user_id, username, password, created_at FROM users WHERE username = #{username}")
    User selectUserByUsername(String username);
    @Insert("INSERT INTO users(username, password, created_at) VALUES (#{username}, #{password}, CURRENT_TIMESTAMP)")
    @Options(useGeneratedKeys = true, keyProperty = "userId", keyColumn = "user_id")
    int insertUser(String username, String password);
}
