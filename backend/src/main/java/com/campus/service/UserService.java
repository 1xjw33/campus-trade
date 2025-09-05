package com.campus.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.campus.config.JwtUtil;
import com.campus.entity.User;
import com.campus.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserMapper userMapper;
    private final JwtUtil jwtUtil;
    private final RedisTemplate<String, Object> redisTemplate;

    public String login(String username, String password) {
        User user = userMapper.selectOne(
                new QueryWrapper<User>().eq("username", username));
        if (user == null || !user.getPassword().equals(password)) {
            throw new RuntimeException("账号或密码错误");
        }
        String token = jwtUtil.createToken(user.getId().toString());
        // Redis 缓存 token 24h
        redisTemplate.opsForValue().set("token:" + user.getId(), token, 24, TimeUnit.HOURS);
        return token;
    }

    public void register(String username, String password) {
        if (userMapper.selectCount(
                new QueryWrapper<User>().eq("username", username)) > 0) {
            throw new RuntimeException("用户名已存在");
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setCreateTime(LocalDateTime.now());
        userMapper.insert(user);
    }
}