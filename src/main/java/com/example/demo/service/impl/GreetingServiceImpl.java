package com.example.demo.service.impl;

import com.example.demo.dto.GreetingResponseDTO;
// import com.example.demo.model.document.GreetingDocument;
import com.example.demo.model.entity.GreetingEntity;
import com.example.demo.repository.jpa.GreetingJpaRepository;
// import com.example.demo.repository.mongo.GreetingMongoRepository;
import com.example.demo.service.GreetingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GreetingServiceImpl implements GreetingService {

    private final GreetingJpaRepository jpaRepository;
    // private final GreetingMongoRepository mongoRepository;

    @Override
    public GreetingResponseDTO getGreeting(String type) {
        // return GreetingResponseDTO.builder()
        // .message("Hello from Mock Oracle")
        // .source("Oracle SQL")
        // .build();

        // if ("mongo".equalsIgnoreCase(type)) {
        // // Retreive from MongoDB
        // GreetingDocument doc = mongoRepository.findAll().stream().findFirst()
        // .orElse(null);

        // String message = (doc != null) ? doc.getMessage() : "Hello from MongoDB
        // (Fallback)!";

        // return GreetingResponseDTO.builder()
        // .message(message)
        // .source("MongoDB")
        // .build();
        // } else {
        // Default to Oracle
        GreetingEntity entity = jpaRepository.findAll().stream().findFirst()
                .orElse(null);

        String message = (entity != null) ? entity.getMessage() : "Hello from Oracle SQL (Fallback)!";

        return GreetingResponseDTO.builder()
                .message(message)
                .source("Oracle SQL")
                .build();
    }
}
