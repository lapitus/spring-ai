package com.example.umlanalyzer.model.request;

import lombok.Data;

@Data
public class AnalysisRequest {
    private String question;

    private String diagramName; // опционально, если используется не дефолтная диаграмма
}