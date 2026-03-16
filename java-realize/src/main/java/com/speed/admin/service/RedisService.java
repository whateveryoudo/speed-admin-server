package com.speed.admin.service;

import java.time.Duration;

import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class RedisService {
    private final RedissonClient redissonClient;

    public void set(String key, String value, Duration duration) {
        redissonClient.getBucket(key).set(value, duration);
    }
}
