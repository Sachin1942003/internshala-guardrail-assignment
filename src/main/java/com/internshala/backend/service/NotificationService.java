package com.internshala.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class NotificationService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    public void notifyUser(Long userId, String message) {

        String key = "notif:" + userId;

        if (redisTemplate.hasKey(key)) {

            redisTemplate.opsForList()
                    .rightPush("user:" + userId + ":pending", message);

        } else {

            System.out.println("Push Notification Sent to User "
                    + userId + ": " + message);

            redisTemplate.opsForValue()
                    .set(key, "1", Duration.ofMinutes(15));
        }
    }
}