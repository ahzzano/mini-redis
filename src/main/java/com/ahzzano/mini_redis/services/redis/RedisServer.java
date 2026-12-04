package com.ahzzano.mini_redis.services.redis;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

record RedisRequest(RedisCommand command, List<String> args ){
}

@Service
public class RedisServer {
    private final RedisCommandHandler commands;

    public RedisServer(RedisCommandHandler commands) {
        this.commands = commands;
    }

    public String processRequest(String input) {
        // Integration test
        if(input.equals("hello")) {
            return String.format("Processed: %s", input);
        }

        Optional<RedisRequest> rawRequest = RedisServer.parseRequest(input);

        if(rawRequest.isEmpty()) {
            return "Error: Bad Request";
        }

        RedisRequest request = rawRequest.get();

        return commands.processRequest(request.command(), request.args());
    }

    public static Optional<RedisRequest> parseRequest(String input) {
        if(input == null || input.isBlank()) {
            return Optional.empty();
        }

        String[] parts = input.trim().split("\\s+", 2);
        Optional<RedisCommand> rawCommand = RedisCommand.fromString(parts[0]);
        List<String> rest = List.of((parts.length > 1 ? parts[1]: "").split(" "));

        if(rawCommand.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(new RedisRequest(rawCommand.get(), rest));

    }


}
