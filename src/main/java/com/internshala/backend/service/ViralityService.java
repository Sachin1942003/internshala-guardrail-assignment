package com.internshala.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class ViralityService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    public void updateScore(Long postId, String type) {

        int value = 0;

        if (type.equals("LIKE")) value = 20;
        else if (type.equals("COMMENT")) value = 50;
        else if (type.equals("BOT")) value = 1;

        String key = "post:" + postId + ":virality_score";

        redisTemplate.opsForValue().increment(key, value);
    }
}