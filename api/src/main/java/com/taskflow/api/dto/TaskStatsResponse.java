package com.taskflow.api.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskStatsResponse {
    private final int totalTask;
    private final int completedTask;
    private final int pendingTask;
    private final String environment;
    private final LocalDateTime generatedAt;

    public TaskStatsResponse(int total, int completed, int pending, String enviroment) {
        this.totalTask = total;
        this.completedTask = completed;
        this.pendingTask = pending;
        this.environment = enviroment;
        this.generatedAt = LocalDateTime.now();
    }
}