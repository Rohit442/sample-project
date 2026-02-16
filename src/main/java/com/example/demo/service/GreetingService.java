package com.example.demo.service;

import com.example.demo.dto.GreetingResponseDTO;

public interface GreetingService {
    GreetingResponseDTO getGreeting(String type);
}
