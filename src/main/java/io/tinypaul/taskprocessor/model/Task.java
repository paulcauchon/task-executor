package io.tinypaul.taskprocessor.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Task {
    private String id;
    private String name;
    private String type;
    private String payload;
    private TaskStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private String result;
    private String errorMessage;
    private Long processingTimeMs;

    public void markAsStarted() {
        if (this.status != TaskStatus.PENDING) {
            throw new IllegalStateException(
                "Can only start tasks in pending status, current status: " + this.status 
            );
        }

        this.status=TaskStatus.PROCESSING;
        this.startedAt=LocalDateTime.now();
    }

    public void markAsCompleted(String result) {
        if (this.status != TaskStatus.PROCESSING) {
            throw new IllegalStateException(
                "Can only complete tasks in processing status, current status: " + this.status
            );
        }

        this.status=TaskStatus.COMPLETED;
        this.completedAt=LocalDateTime.now();
        this.result=result;
        this.processingTimeMs= calculateProcessingTime();
    }

    public void markAsFailed(String errorMessage) {
        if (this.status != TaskStatus.PROCESSING) {
            throw new IllegalStateException(
                "Can only fail a task in processing status, current status: " + this.status
            );
        }

        this.status=TaskStatus.FAILED;
        this.completedAt=LocalDateTime.now();
        this.errorMessage=errorMessage;
        this.processingTimeMs=calculateProcessingTime();
    }

    private Long calculateProcessingTime(){
        if (startedAt == null || completedAt == null) {
            return null;
        }
        return java.time.Duration.between(startedAt, completedAt).toMillis();
    }

    public boolean isTerminal() {
        return this.status == TaskStatus.COMPLETED || this.status == TaskStatus.CANCELED || this.status == TaskStatus.FAILED;
    }

    public boolean isProcessing() {
        return this.status == TaskStatus.PROCESSING;
    }
}
