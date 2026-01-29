package io.tinypaul.taskprocessor.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import io.tinypaul.taskprocessor.model.Task;
import io.tinypaul.taskprocessor.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Random;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
@Slf4j
public class TaskExecutorService {
    
    private final TaskRepository taskRepository;
    private final Random random = new Random();

    @Async("taskExecutor")
    public void submitTask(Task task) {
        log.info("Starting execution of task: {}", task.getId());

        try {
            task.markAsStarted();
            taskRepository.save(task);

            String result = processTask(task);

            task.markAsCompleted(result);
            taskRepository.save(task);
        }
        catch (Exception e) {
            log.error("Error executing task {}: {}", task.getId(), e.getMessage());
            task.markAsFailed(e.getMessage());
            taskRepository.save(task);
        }
    }

    private String processTask(Task task) throws InterruptedException {
        log.debug("Processing task type: {}", task.getType());

        return switch (task.getType()) {
            case "thumbnail" -> generateThumbnail(task);
            case "watermark" -> applyWatermark(task);
            case "analyze" -> analyzeImage(task);
            case "convert" -> convertFormat(task);
            default -> throw new IllegalArgumentException("Unknown task type: " + task.getType());
        };
    }

    private String generateThumbnail(Task task) throws InterruptedException {
        // Simulate CPU-bound work (200-1000ms)
        int processingTime = 200 + random.nextInt(800);
        TimeUnit.MILLISECONDS.sleep(processingTime);
        
        return "Thumbnail generated successfully";
    }
    
    private String applyWatermark(Task task) throws InterruptedException {
        // Simulate CPU-bound work (300-800ms)
        int processingTime = 300 + random.nextInt(500);
        TimeUnit.MILLISECONDS.sleep(processingTime);
        
        return "Watermark applied successfully";
    }
    
    private String analyzeImage(Task task) throws InterruptedException {
        // Simulate heavyweight ML inference (1-3 seconds)
        int processingTime = 1000 + random.nextInt(2000);
        TimeUnit.MILLISECONDS.sleep(processingTime);
        
        return "Image analysis complete: faces=2, objects=5, nsfw=false";
    }
    
    private String convertFormat(Task task) throws InterruptedException {
        // Simulate format conversion (500-1500ms)
        int processingTime = 500 + random.nextInt(1000);
        TimeUnit.MILLISECONDS.sleep(processingTime);
        
        return "Format converted successfully";
    }

}