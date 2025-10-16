package com.example.Ai_Interviewer.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GeminiConfig {

    @Bean(value = "resume")
    public ChatClient chatClient(ChatClient.Builder build){
        return build.build();
    }
}
