package com.internshala.backend.scheduler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class NotificationScheduler {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Scheduled(fixedRate = 300000) // every 5 min
    public void processNotifications() {

        Set<String> keys = redisTemplate.keys("user:*:pending");

        if (keys == null) return;

        for (String key : keys) {

            Long size = redisTemplate.opsForList().size(key);

            if (size != null && size > 0) {

            	System.out.println(
            		    "Summarized Push Notification: Bot X and " + size + " others interacted with your posts."
            		);

                redisTemplate.delete(key);
            }
        }
    }
}