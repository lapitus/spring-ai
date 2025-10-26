package com.example.umlanalyzer.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GigaChatConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {
        ChatClient chatClient = builder.build();
        return chatClient;
    }
}
