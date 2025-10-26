package com.example.umlanalyzer.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UmlAnalysisService {

    private final ChatClient chatClient;
    private final PromptEngineeringService promptService;
    private final DiagramStorageService diagramStorageService;

    public String analyzeUmlDiagram(String userQuestion, String diagramName) {
        try {
            // Загружаем диаграмму
            String diagramContent =  diagramStorageService.loadDiagram(diagramName);


            // Формируем системный промт
            String systemPrompt = promptService.buildSystemPrompt(diagramContent);

            log.info("Analyzing diagram '{}' with question: {}",
                    diagramName != null ? diagramName : "default", userQuestion);

            // Отправляем запрос в GigaChat
            return chatClient.prompt()
                    .system(systemPrompt)
                    .user(userQuestion)
                    .call()
                    .content();

        } catch (Exception e) {
            log.error("Error during UML analysis", e);
            throw new RuntimeException("Failed to analyze UML diagram: " + e.getMessage(), e);
        }
    }
}