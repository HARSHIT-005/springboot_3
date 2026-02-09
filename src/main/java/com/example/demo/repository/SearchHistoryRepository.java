package com.example.demo.repository;

import com.example.demo.models.SearchHistory;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface SearchHistoryRepository extends MongoRepository<SearchHistory, String> {
    List<SearchHistory> findByUsername(String username);
}
