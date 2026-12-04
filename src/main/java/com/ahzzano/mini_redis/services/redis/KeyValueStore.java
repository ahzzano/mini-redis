package com.ahzzano.mini_redis.services.redis;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;

@Component
public class KeyValueStore {
    private final ConcurrentHashMap<String, String> data = new ConcurrentHashMap<>();

    public Optional<String> get(String key) {
        return Optional.ofNullable(data.get(key));
    }

    public void set(String key, String value) {
        data.put(key, value);
    }

    public boolean delete(String key) {
        return data.remove(key) != null;
    }

    public Map<String,String> snapshot() {
        return Map.copyOf(data);
    }
}
