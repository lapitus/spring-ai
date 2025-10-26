package com.example.umlanalyzer.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;
import org.springframework.util.StreamUtils;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class DiagramStorageService {

    private final Map<String, String> diagramCache = new HashMap<>();
    private final ResourceLoader resourceLoader;

    private static final String DEFAULT_DIAGRAM_NAME = "diagrama";
    private static final String DIAGRAMS_PATH = "classpath:diagrams/";

    public DiagramStorageService(ResourceLoader resourceLoader) {
        this.resourceLoader = resourceLoader;
    }

    public String loadDiagram(String diagramName) {
        try {
            String nameToLoad = (diagramName == null || diagramName.trim().isEmpty())
                    ? DEFAULT_DIAGRAM_NAME
                    : diagramName;

            // Проверяем кэш
            if (diagramCache.containsKey(nameToLoad)) {
                log.info("Loading diagram '{}' from cache", nameToLoad);
                return diagramCache.get(nameToLoad);
            }

            // Загружаем из resources
            String resourcePath = DIAGRAMS_PATH + nameToLoad + ".puml";
            Resource resource = resourceLoader.getResource(resourcePath);

            if (!resource.exists()) {
                log.warn("Diagram '{}' not found, using default diagram", nameToLoad);
                return loadDefaultDiagram();
            }

            String content = StreamUtils.copyToString(resource.getInputStream(), StandardCharsets.UTF_8);

            // Сохраняем в кэш
            diagramCache.put(nameToLoad, content);
            log.info("Diagram '{}' loaded successfully", nameToLoad);

            return content;

        } catch (Exception e) {
            log.error("Error loading diagram: {}", diagramName, e);
            throw new RuntimeException("Failed to load diagram: " + diagramName, e);
        }
    }

    public String loadDefaultDiagram() {
        return loadDiagram(DEFAULT_DIAGRAM_NAME);
    }

    public void updateDiagram(String diagramName, String content) {
        diagramCache.put(diagramName, content);
        log.info("Diagram '{}' updated in cache", diagramName);
    }

    public Map<String, String> getAvailableDiagrams() {
        Map<String, String> diagrams = new HashMap<>();
        // В реальном приложении можно сканировать папку diagrams
        diagrams.put(DEFAULT_DIAGRAM_NAME, "Default system architecture");
        diagrams.put("technical-dependencies", "Technical dependencies diagram");
        return diagrams;
    }

    public boolean diagramExists(String diagramName) {
        try {
            String resourcePath = DIAGRAMS_PATH + diagramName + ".puml";
            Resource resource = resourceLoader.getResource(resourcePath);
            return resource.exists();
        } catch (Exception e) {
            return false;
        }
    }
}