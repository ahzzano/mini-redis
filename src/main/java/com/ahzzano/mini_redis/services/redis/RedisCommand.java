package com.ahzzano.mini_redis.services.redis;

import java.util.Optional;

public enum RedisCommand {
    ECHO,
    SET,
    GET,
    DEL,
    PING;

    public static Optional<RedisCommand> fromString(String value) {
        if(value == null || value.isBlank()) {
            return Optional.empty();
        }
        try {
            return Optional.of(RedisCommand.valueOf(value.trim().toUpperCase()));
        } catch(IllegalArgumentException e) {
            return Optional.empty();
        }
    }
}
