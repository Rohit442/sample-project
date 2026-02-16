package com.example.demo.controller;

import com.example.demo.dto.GreetingResponseDTO;
import com.example.demo.service.GreetingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/greet")
@RequiredArgsConstructor
public class GreetingController {

    private final GreetingService greetingService;

    @GetMapping
    public ResponseEntity<GreetingResponseDTO> getGreeting(
            @RequestParam(required = false, defaultValue = "oracle") String type) {
        return ResponseEntity.ok(greetingService.getGreeting(type));
    }
}
