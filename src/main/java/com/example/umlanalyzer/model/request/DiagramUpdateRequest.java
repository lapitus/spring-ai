package com.example.umlanalyzer.model.request;

import lombok.Data;

@Data
public class DiagramUpdateRequest {
    private String diagramContent;

    private String diagramName;
}