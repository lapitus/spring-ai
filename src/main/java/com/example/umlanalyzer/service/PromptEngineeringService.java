package com.example.umlanalyzer.service;

import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.StreamUtils;

import java.nio.charset.StandardCharsets;

@Service
public class PromptEngineeringService {

    public String buildSystemPrompt(String umlDiagramContent) {
        return """
            Ты — эксперт по анализу UML-диаграмм и технических зависимостей.
            Тебе будет предоставлена UML-диаграмма в формате PlantUML.
            
            Твои задачи:
            1. Анализировать архитектурные компоненты и их взаимосвязи
            2. Определять последствия отказа компонентов
            3. Предлагать решения для повышения отказоустойчивости
            4. Давать точные и структурированные ответы
            
            Особое внимание удели:
            - Причинно-следственным связям
            - Влиянию отказа одних компонентов на другие
            - Критическим точкам отказа
            - Рекомендациям по улучшению архитектуры
            
            Будь точен, лаконичен и профессионально ориентирован.
            
            UML Диаграмма для анализа:
            %s
            """.formatted(umlDiagramContent);
    }
}