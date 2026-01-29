package io.tinypaul.taskprocessor.repository;


import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.Optional;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

import io.tinypaul.taskprocessor.model.Task;
import io.tinypaul.taskprocessor.model.TaskStatus;

@Repository
public class TaskRepository {

    private final Map<String, Task> storage = new ConcurrentHashMap<>();

    public Task save(Task task) {
        storage.put(task.getId(), task);
        return task;
    }

    public Optional<Task> findById(String id) {
        return Optional.ofNullable(storage.get(id));
    }

    public List<Task> findByStatus(TaskStatus status) {
        return storage.values().stream()
                .filter(task -> task.getStatus() == status)
                .collect(Collectors.toList());
    }

    public void deleteById(String id) {
        storage.remove(id);
    }

    public List<Task> findAll() {
        return new ArrayList<Task>(storage.values());
    }

    public boolean existsById(String id) {
        return storage.containsKey(id);
    }

    public long count() {
        return storage.size();
    }
}