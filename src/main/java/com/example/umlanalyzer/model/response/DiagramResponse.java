package com.example.umlanalyzer.model.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DiagramResponse {
    private String diagramName;
    private String diagramContent;
    private LocalDateTime timestamp;
    private String status;
}