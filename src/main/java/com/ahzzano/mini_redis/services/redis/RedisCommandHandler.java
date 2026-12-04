package com.ahzzano.mini_redis.services.redis;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

@FunctionalInterface
interface CommandHandler {
    String handle(List<String> args) ;
}

@Component
public class RedisCommandHandler {
    private final Map<RedisCommand, CommandHandler> handlers = new HashMap<>();

    public RedisCommandHandler() {
        handlers.put(RedisCommand.PING, args -> "PONG");
    }

    public String processRequest(RedisCommand command, List<String>args) {
        if (!handlers.containsKey(command)) {
            return "Error: command not implemented";
        }

        CommandHandler handler = handlers.get(command);
        String response = handler.handle(args);

        return response;
    }

}
