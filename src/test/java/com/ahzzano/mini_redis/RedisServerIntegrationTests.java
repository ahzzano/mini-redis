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
    void pingTest() throws Exception {
        try(Socket socket = new Socket("localhost", 6732)) {
            socket.setSoTimeout(1000);
            var out = new PrintWriter(socket.getOutputStream(), true); // true = autoflush
            var in = new BufferedReader(new  InputStreamReader(socket.getInputStream()));

            out.print("PING\r\n");
            out.flush();

            assertEquals("PONG", in.readLine());

        }

    }

    @Test
    void echoTest() throws Exception {
        try(Socket socket = new Socket("localhost", 6732)) {
            socket.setSoTimeout(1000);
            var out = new PrintWriter(socket.getOutputStream(), true); // true = autoflush
            var in = new BufferedReader(new  InputStreamReader(socket.getInputStream()));

            out.print("ECHO love me baby\r\n");
            out.flush();

            assertEquals("love me baby", in.readLine());

        }

    }

    @Test
    void basicKVStore() throws Exception {
        try(Socket socket = new Socket("localhost", 6732)) {
            socket.setSoTimeout(1000);
            var out = new PrintWriter(socket.getOutputStream(), true); // true = autoflush
            var in = new BufferedReader(new  InputStreamReader(socket.getInputStream()));

            out.print("SET waifu Talia Yang\r\n");
            out.flush();

            assertEquals("+OK", in.readLine());

            out.print("GET waifu\r\n");
            out.flush();;

            assertEquals("Talia Yang", in.readLine());

        }
    }

    @Test
    void deleteKey() throws Exception {
        try(Socket socket = new Socket("localhost", 6732)) {
            socket.setSoTimeout(1000);
            var out = new PrintWriter(socket.getOutputStream(), true);
            var in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            out.print("SET delme 1\r\n");
            out.flush();
            assertEquals("+OK", in.readLine());

            out.print("DEL delme missing\r\n");
            out.flush();
            assertEquals(":1", in.readLine());

            out.print("GET delme\r\n");
            out.flush();
            assertEquals("-ERR key not found", in.readLine());
        }
    }

}
