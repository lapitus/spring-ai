package com.example.umlanalyzer.controller;

import com.example.umlanalyzer.model.request.DiagramRequest;
import com.example.umlanalyzer.model.response.DiagramResponse;
import com.example.umlanalyzer.service.DiagramStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/diagrams")
@RequiredArgsConstructor
public class DiagramController {

    private final DiagramStorageService diagramStorageService;

    @GetMapping("/load")
    public ResponseEntity<DiagramResponse> loadDiagram(@RequestParam(required = false) String diagramName) {
        try {
            String content = diagramStorageService.loadDiagram(diagramName);

            DiagramResponse response = new DiagramResponse(
                    diagramName != null ? diagramName : "default",
                    content,
                    LocalDateTime.now(),
                    "SUCCESS"
            );

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            DiagramResponse response = new DiagramResponse(
                    diagramName != null ? diagramName : "default",
                    null,
                    LocalDateTime.now(),
                    "ERROR: " + e.getMessage()
            );
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/load")
    public ResponseEntity<DiagramResponse> loadDiagramPost(@RequestBody DiagramRequest request) {
        return loadDiagram(request.getDiagramName());
    }

    @GetMapping("/default")
    public ResponseEntity<DiagramResponse> loadDefaultDiagram() {
        return loadDiagram(null);
    }

    @GetMapping("/available")
    public ResponseEntity<Map<String, String>> getAvailableDiagrams() {
        return ResponseEntity.ok(diagramStorageService.getAvailableDiagrams());
    }

    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Diagram service is running");
    }
}