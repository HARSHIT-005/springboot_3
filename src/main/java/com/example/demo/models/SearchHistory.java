package com.example.demo.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@Document(collection = "search_history")
public class SearchHistory {
    @Id
    private String id;
    private String username;
    private String prompt;
    private String response;
    private LocalDateTime timestamp;

    public SearchHistory() {
    }

    public SearchHistory(String username, String prompt, String response) {
        this.username = username;
        this.prompt = prompt;
        this.response = response;
        this.timestamp = LocalDateTime.now();
    }
}
