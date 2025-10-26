package com.example.umlanalyzer.controller;

import com.example.umlanalyzer.model.ChatMessage;
import com.example.umlanalyzer.model.UserSession;
import com.example.umlanalyzer.service.DiagramStorageService;
import com.example.umlanalyzer.service.PromptEngineeringService;
import jakarta.servlet.http.HttpSession;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api")
public class ChatController {

    @Autowired
    private ChatClient chatClient;
    @Autowired
    private PromptEngineeringService promptEngineeringService;
    @Autowired
    private DiagramStorageService diagramStorageService;


    @PostMapping("/start")
    public ResponseEntity<?> startChat(@RequestBody UserSession userSession, HttpSession session) {
        // Сохраняем информацию о пользователе в сессии
        session.setAttribute("username", userSession.getUsername());
        session.setAttribute("userId", userSession.getUserId());

        return ResponseEntity.ok().build();
    }

    @PostMapping("/send")
    public ResponseEntity<ChatMessage> sendMessage(@RequestBody ChatMessage message, HttpSession session) {
        String username = (String) session.getAttribute("username");

        if (username == null) {
            return ResponseEntity.badRequest().build();
        }

        String umlDiagramContent = diagramStorageService.loadDefaultDiagram();
        String result = chatClient.prompt()
                .system(promptEngineeringService.buildSystemPrompt(umlDiagramContent))
                .user(message.getMessage())
                .call()
                .content();
        System.out.println(result);
        ChatMessage chatMessage = new ChatMessage();
        chatMessage.setResponse(result);
        return ResponseEntity.ok(chatMessage);
    }
}
