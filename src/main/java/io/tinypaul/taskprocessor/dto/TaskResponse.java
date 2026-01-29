package io.tinypaul.taskprocessor.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

import io.tinypaul.taskprocessor.model.Task;
import io.tinypaul.taskprocessor.model.TaskStatus;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TaskResponse {

    private String id;
    private String name;
    private String type;
    private TaskStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private String result;
    private String errorMessage;
    private Long processingTimeMs;

    public static TaskResponse from(Task task) {
        return TaskResponse.builder()
        .id(task.getId())
        .name(task.getName())
        .type(task.getType())
        .status(task.getStatus())
        .createdAt(task.getCreatedAt())
        .startedAt(task.getStartedAt())
        .completedAt(task.getCompletedAt())
        .result(task.getResult())
        .errorMessage(task.getErrorMessage())
        .processingTimeMs(task.getProcessingTimeMs())
        .build();
    }

    public String getStatusMessage() {
        return switch (status) {
            case PENDING -> "Task is pending.";
            case CANCELED -> "Task was canceled.";
            case PROCESSING -> "Task is processing.";
            case COMPLETED -> "Task is completed.";
            case FAILED -> "Task failed: " + (errorMessage != null ? errorMessage : "Unknown error.");
        };
    }

}
