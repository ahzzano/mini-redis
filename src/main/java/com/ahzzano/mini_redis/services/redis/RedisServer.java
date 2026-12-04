package com.ahzzano.mini_redis.services.redis;

import org.springframework.stereotype.Service;

@Service
public class RedisServer {
    private final RedisCommands commands;

    public RedisServer(RedisCommands commands) {
        this.commands = commands;
    }

    public String processRequest(String request) {
        return String.format("Processed: %s", request);
    }

}
