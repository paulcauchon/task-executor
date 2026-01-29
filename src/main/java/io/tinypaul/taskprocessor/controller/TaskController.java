package io.tinypaul.taskprocessor.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.tinypaul.taskprocessor.dto.TaskRequest;
import io.tinypaul.taskprocessor.dto.TaskResponse;
import io.tinypaul.taskprocessor.model.TaskStatus;
import io.tinypaul.taskprocessor.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@Slf4j
public class TaskController {
    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest taskRequest) {
        log.info("Received request to create task, {}, of type: {}", taskRequest.getName(),taskRequest.getType());
        TaskResponse taskResponse = taskService.createTask(taskRequest);
        log.info("Task created with ID: {}", taskResponse.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(taskResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTask(@PathVariable String id) {
        log.info("Received request to get task with ID: {}", id);
        TaskResponse taskResponse = taskService.getTask(id);
        log.info("Task retrieved with ID: {}", taskResponse.getId());
        return ResponseEntity.ok(taskResponse);
    }

    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks() {
        log.info("Received request to get all tasks");
        List<TaskResponse> tasks = taskService.getAllTasks();
        log.info("Retrieved {} tasks", tasks.size());
        return ResponseEntity.ok(tasks);
    }

    @GetMapping(params = "status")
    public ResponseEntity<List<TaskResponse>> getTasksByStatus(@RequestParam("status") TaskStatus status) {
        log.info("Received request to get tasks with status: {}", status);
        List<TaskResponse> tasks = taskService.getTaskByStatus(status);
        log.info("Retrieved {} tasks with status: {}", tasks.size(), status);
        return ResponseEntity.ok(tasks);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable String id) {

        log.info("Received request to delete task with ID: {}", id);
        taskService.deleteTask(id);
        log.info("Task deleted with ID: {}", id);
        return ResponseEntity.noContent().build();
    }
}