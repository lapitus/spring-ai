package com.example.umlanalyzer.controller;

import com.example.umlanalyzer.service.DiagramStorageService;
import com.example.umlanalyzer.service.PromptEngineeringService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatControllerOld {
    @Autowired
    private ChatClient chatClient;
    @Autowired
    private PromptEngineeringService promptEngineeringService;
    @Autowired
    private DiagramStorageService diagramStorageService;

    @GetMapping("/test")
    public String getAnswer(String answer) {
        return chatClient.prompt("Расскажи шутку").call().content();

    }

    @GetMapping("/tt")
    public String tt () {
        String umlDiagramContent = diagramStorageService.loadDefaultDiagram();
        String result = chatClient.prompt()
                .system(promptEngineeringService.buildSystemPrompt(umlDiagramContent))
                .user("Какие компоненты пострадают, еслии отключить ppgod-tcpfp1m и ppgod-tcpfp1s?")
                .call()
                .content();
        System.out.println(result);
        return result;
    }
}
