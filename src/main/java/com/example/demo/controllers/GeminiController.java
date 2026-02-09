package com.example.demo.controllers;

import com.example.demo.dto.QueryRequest;
import com.example.demo.models.SearchHistory;
import com.example.demo.services.GeminiService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/gemini")
public class GeminiController {

    private final GeminiService geminiService;

    public GeminiController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @PostMapping("/query")
    public String queryGemini(@RequestBody QueryRequest request) {
        return geminiService.getGeminiResponse(request.getUsername(), request.getPrompt());
    }

    @GetMapping("/history/{username}")
    public List<SearchHistory> getHistory(@PathVariable String username) {
        return geminiService.getHistoryByUsername(username);
    }

    @GetMapping("/history")
    public List<SearchHistory> getAllHistory() {
        return geminiService.getAllHistory();
    }
}
