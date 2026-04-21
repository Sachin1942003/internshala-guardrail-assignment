package com.internshala.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class GuardrailService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    // Horizontal cap
    public boolean canBotComment(Long postId) {

        String key = "post:" + postId + ":bot_count";

        Long count = redisTemplate.opsForValue().increment(key);

        if (count > 100) {
            // revert the increment
            redisTemplate.opsForValue().decrement(key);
            return false;
        }

        return true;
    }

    // Cooldown cap
    public boolean checkCooldown(Long botId, Long userId) {

        String key = "cooldown:bot_" + botId + ":user_" + userId;

        if (redisTemplate.hasKey(key)) {
            return false;
        }

        redisTemplate.opsForValue()
                .set(key, "1", Duration.ofMinutes(10));

        return true;
    }
}