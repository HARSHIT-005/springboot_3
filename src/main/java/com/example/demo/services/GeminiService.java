package com.example.demo.services;

import com.example.demo.models.SearchHistory;
import com.example.demo.repository.SearchHistoryRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import java.util.*;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final String API_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=";

    private final SearchHistoryRepository repository;
    private final RestTemplate restTemplate;

    public GeminiService(SearchHistoryRepository repository) {
        this.repository = repository;
        this.restTemplate = new RestTemplate();
    }

    
    public List<SearchHistory> getHistoryByUsername(String username) {
        return repository.findByUsername(username);
    }

    public List<SearchHistory> getAllHistory() {
        return repository.findAll();
    }
}
