package com.taskflow.api.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/health")
public class HealthCheckController {

    @GetMapping
    public Map<String, Object> checkHealth() {
        return Map.of(
                "status", "UP",
                "service", "Taskflow API",
                "timestamp", LocalDateTime.now()
        );
    }

    @GetMapping("/mensaje")
    public String mostrarMensaje() {
        return "Hola";
    }
}