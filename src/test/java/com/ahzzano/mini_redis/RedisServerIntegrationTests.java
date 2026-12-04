package com.ahzzano.mini_redis;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RedisServerIntegrationTests {

    @Test
    void echoesRequest() throws Exception {

        try(Socket socket = new Socket("localhost", 6732)) {
            socket.setSoTimeout(1000);
            var out = new PrintWriter(socket.getOutputStream(), true); // true = autoflush
            var in = new BufferedReader(new  InputStreamReader(socket.getInputStream()));

            out.print("hello\r\n");
            out.flush();

            assertEquals("Processed: hello", in.readLine());

        } catch (Exception e) {
            throw e;
        }

    }

}
