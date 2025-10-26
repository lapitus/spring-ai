package com.example.umlanalyzer.model.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnalysisResponse {
    private String answer;
    private String diagramName;
    private LocalDateTime timestamp;
    private String modelUsed;
}