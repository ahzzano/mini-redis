package com.ahzzano.mini_redis.services.storage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

import com.ahzzano.mini_redis.services.redis.KeyValueStore;

class StorageServiceTest {

    @Test
    void putThenDumpContainsEntry() {
        StorageService storageService = new StorageService(new KeyValueStore());

        storageService.put("key1", "value1");

        assertEquals("value1", storageService.dump().get("key1"));
    }

    @Test
    void overwriteKeepsLatestValue() {
        StorageService storageService = new StorageService(new KeyValueStore());

        storageService.put("key1", "value1");
        storageService.put("key1", "value2");

        assertEquals("value2", storageService.dump().get("key1"));
    }

    @Test
    void dumpResultIsImmutable() {
        StorageService storageService = new StorageService(new KeyValueStore());

        storageService.put("key1", "value1");
        Map<String, String> dump = storageService.dump();

        assertThrows(UnsupportedOperationException.class, () -> dump.put("key2", "value2"));
    }
}
