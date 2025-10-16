package com.example.Ai_Interviewer.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;
import com.example.Ai_Interviewer.controller.SocketHandler;

@Configuration
@EnableWebSocket
public class SocketConfig implements WebSocketConfigurer{


    private final SocketHandler socketHandler;

    public SocketConfig(SocketHandler socketHandler) {
        this.socketHandler = socketHandler;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler((WebSocketHandler) socketHandler, "/ws")
                .setAllowedOrigins("*");  // Allow React frontend
    }
}
