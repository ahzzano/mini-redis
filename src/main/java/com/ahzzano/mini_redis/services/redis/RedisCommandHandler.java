package com.ahzzano.mini_redis.services.redis;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Component;

@FunctionalInterface
interface CommandHandler {
    String handle(List<String> args) ;
}

@Component
public class RedisCommandHandler {
    private final Map<RedisCommand, CommandHandler> handlers = new HashMap<>();
    private KeyValueStore store;


    public RedisCommandHandler(KeyValueStore store) {
        this.store = store;

        handlers.put(RedisCommand.PING, args -> "PONG");
        handlers.put(RedisCommand.ECHO, args -> String.join(" ", args));
        handlers.put(RedisCommand.SET, args -> this.setKey(args));
        handlers.put(RedisCommand.GET, args -> this.getKey(args));
        handlers.put(RedisCommand.DEL, args -> this.deleteKey(args));
    }

    private String setKey(List<String> args) {
        if (args.size() < 2) {
            return "-ERR not enough args";
        }

        String key = args.getFirst();
        String value = String.join(" ", args.subList(1, args.size()));

        this.store.set(key, value);
        return "+OK";
    }

    private String getKey(List<String> args) {
        if(args.size() < 1) {
            return "-ERR not enough args";
        }

        String key = args.getFirst();
        Optional<String> value = this.store.get(key);

        if(value.isPresent()) {
            return value.get();
        }

        return "-ERR key not found";

    }

    private String deleteKey(List<String> args) {
        if (args.isEmpty() || args.getFirst().isBlank()) {
            return "-ERR not enough args";
        }

        // Redis DEL replies with the number of keys actually removed
        long deleted = args.stream().filter(this.store::delete).count();
        return ":" + deleted;
    }

    public String processRequest(RedisCommand command, List<String>args) {
        if (!handlers.containsKey(command)) {
            return "-ERR command not implemented";
        }

        CommandHandler handler = handlers.get(command);
        String response = handler.handle(args);

        return response;
    }

}
