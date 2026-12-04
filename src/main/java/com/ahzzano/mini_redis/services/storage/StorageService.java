package com.ahzzano.mini_redis.services.storage;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.ahzzano.mini_redis.services.redis.KeyValueStore;

@Service
public class StorageService {
    private final KeyValueStore store;

    public StorageService(KeyValueStore store) {
        this.store = store;
    }

    public void put(String key, String value) {
        store.set(key, value);
    }

    public Map<String,String> dump() {
        return store.snapshot();
    }
}
