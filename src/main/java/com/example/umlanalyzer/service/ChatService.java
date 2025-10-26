package com.example.umlanalyzer.service;

import com.example.umlanalyzer.model.ChatMessage;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    public ChatMessage processMessage(ChatMessage message) {
        // Здесь ваша логика обработки сообщений ботом
        String response = generateResponse(message.getMessage());
        message.setResponse(response);
        return message;
    }

    private String generateResponse(String userMessage) {
        // Простая логика ответов (замените на вашу)
        userMessage = userMessage.toLowerCase();

        if (userMessage.contains("привет") || userMessage.contains("здравствуй")) {
            return "Привет! Как я могу помочь вам сегодня?";
        } else if (userMessage.contains("как дела")) {
            return "У меня все отлично! Готов помочь вам с любыми вопросами.";
        } else if (userMessage.contains("спасибо")) {
            return "Пожалуйста! Обращайтесь еще!";
        } else {
            return "Я еще учусь и не совсем понял ваш вопрос. Можете переформулировать?";
        }
    }
}
