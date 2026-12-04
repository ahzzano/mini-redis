package com.ahzzano.mini_redis.services.redis;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.config.EnableIntegration;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.integration.ip.dsl.Tcp;

@Configuration
@EnableIntegration
public class RedisServerConfig {
    @Bean
    public  IntegrationFlow tcpServerFlow(RedisServer server) {
        return IntegrationFlow.from(Tcp.inboundGateway(Tcp.nioServer(6732).backlog(1024)))
        .transform(bytes -> new String((byte[] ) bytes))
        .handle(server)
        .get();
    }

}
