package com.example.umlanalyzer.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/")
    public String home() {
        return "index"; // Первая страница с представлением
    }

    @GetMapping("/chat")
    public String chat() {
        return "chat"; // Страница чата
    }
}
