package com.example.umlanalyzer.controller;

import com.example.umlanalyzer.model.request.AnalysisRequest;
import com.example.umlanalyzer.model.request.DiagramUpdateRequest;
import com.example.umlanalyzer.model.response.AnalysisResponse;
import com.example.umlanalyzer.service.DiagramStorageService;
import com.example.umlanalyzer.service.UmlAnalysisService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/uml")
@RequiredArgsConstructor
public class UmlAnalysisController {

    private final UmlAnalysisService umlAnalysisService;
    private final DiagramStorageService diagramStorageService;

    @PostMapping("/analyze")
    public ResponseEntity<AnalysisResponse> analyzeDiagram(AnalysisRequest request) {
        String answer = umlAnalysisService.analyzeUmlDiagram(request.getQuestion(), request.getDiagramName());

        AnalysisResponse response = new AnalysisResponse(
                answer,
                request.getDiagramName() != null ? request.getDiagramName() : "default",
                LocalDateTime.now(),
                "GigaChat"
        );

        return ResponseEntity.ok(response);
    }

    @PutMapping("/diagram")
    public ResponseEntity<String> updateDiagram(@RequestBody DiagramUpdateRequest request) {
        diagramStorageService.updateDiagram(request.getDiagramName(), request.getDiagramContent());
        return ResponseEntity.ok("Diagram updated successfully");
    }
}