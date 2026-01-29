package io.tinypaul.taskprocessor.service;

import java.util.*;
import java.util.stream.Collectors;

import io.tinypaul.taskprocessor.dto.TaskRequest;
import io.tinypaul.taskprocessor.dto.TaskResponse;
import io.tinypaul.taskprocessor.exception.TaskNotFoundException;
import io.tinypaul.taskprocessor.model.Task;
import io.tinypaul.taskprocessor.model.TaskStatus;
import io.tinypaul.taskprocessor.repository.TaskRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;


import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class TaskService {
    
    private final TaskRepository taskRepository;
    private final TaskExecutorService taskExecutorService;

    public TaskResponse createTask(TaskRequest request) {
        log.info("Submitting new task: {}", request.getName());

        Task task = Task.builder()
        .id(UUID.randomUUID().toString())
        .name(request.getName())
        .type(request.getType())
        .payload(request.getPayload())
        .status(TaskStatus.PENDING)
        .createdAt(LocalDateTime.now())
        .build();
        log.info("Built task with ID: {}", task.getId());
        taskRepository.save(task);
        log.info("Saved task with ID: {}", task.getId());
        taskExecutorService.submitTask(task);
        log.info("Submitted task with ID: {}", task.getId());
        return TaskResponse.from(task);
    }

    public TaskResponse getTask(String taskId) {
        log.info("Fetching task with ID: {}", taskId);
        Task task = taskRepository.findById(taskId)
            .orElseThrow(() -> new TaskNotFoundException("Task not found with ID: " + taskId));
        return TaskResponse.from(task);
    }

    public List<TaskResponse> getAllTasks() {
        log.info("Fetching all tasks");
        return taskRepository.findAll().stream()
            .map(TaskResponse::from)
            .collect(Collectors.toList());
    }

    public void cancelTask(String taskId) {
        log.info("Canceling task with ID: {}", taskId);
        Task task = taskRepository.findById(taskId)
            .orElseThrow(() -> new TaskNotFoundException("Task not found with ID: " + taskId));

        if (task.getStatus() == TaskStatus.PENDING) {
            task.setStatus(TaskStatus.CANCELED);
            taskRepository.save(task);
            log.info("Canceled task with ID: {}", taskId);
        } else {
            throw new IllegalStateException("Only pending tasks can be canceled. Current status: " + task.getStatus());
        }
    }

    public void deleteTask(String taskId) {
        log.info("Deleting task with ID: {}", taskId);
        if (!taskRepository.existsById(taskId)) {
            throw new TaskNotFoundException("Task not found with ID: " + taskId);
        }
        taskRepository.deleteById(taskId);
        log.info("Deleted task with ID: {}", taskId);
    }

    public List<TaskResponse> getTaskByStatus(TaskStatus status) {
        log.info("Fetching tasks with status: {}", status);
        return taskRepository.findByStatus(status).stream()
            .map(TaskResponse::from)
            .collect(Collectors.toList());
    }
}
