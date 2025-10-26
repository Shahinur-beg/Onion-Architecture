package com.example.payment.infrastructure.cache;

import org.springframework.stereotype.Component;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RedisCacheAdapter {
    private final ConcurrentHashMap<String, String> cache = new ConcurrentHashMap<>();
    public void put(String key, String value) { cache.put(key,value); }
    public String get(String key) { return cache.get(key); }
}
