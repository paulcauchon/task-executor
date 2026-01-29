package io.tinypaul.taskprocessor.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class TaskTest {
    
    @Test
    void testTaskBuilder() {
        Task task = Task.builder()
                .id(UUID.randomUUID().toString())
                .name("Sample Task")
                .type("TypeA")
                .status(TaskStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();

        assertNotNull(task.getId());
        assertEquals("Sample Task", task.getName());
        assertEquals(TaskStatus.PENDING, task.getStatus());
    }

    @Test
    void testMarkAsStarted() {
        Task task = Task.builder()
                .id(UUID.randomUUID().toString())
                .name("Sample Task")
                .type("TypeA")
                .status(TaskStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();

        task.markAsStarted();
        assertEquals(TaskStatus.PROCESSING, task.getStatus());
        assertNotNull(task.getStartedAt());
    }

    @Test
    void testMarkAsCompleted() {
        Task task = Task.builder()
                .id(UUID.randomUUID().toString())
                .name("Sample Task")
                .type("TypeA")
                .status(TaskStatus.PROCESSING)
                .createdAt(LocalDateTime.now())
                .startedAt(LocalDateTime.now().minusMinutes(5))
                .build();

        task.markAsCompleted("Success Result");
        assertEquals(TaskStatus.COMPLETED, task.getStatus());
        assertNotNull(task.getCompletedAt());
        assertEquals("Success Result", task.getResult());
        assertNotNull(task.getProcessingTimeMs());
    }

    @Test
    void testMarkAsStartedFromWrongState() {   
        Task task = Task.builder()
                .id(UUID.randomUUID().toString())
                .name("Sample Task")
                .type("TypeA")
                .status(TaskStatus.COMPLETED)
                .createdAt(LocalDateTime.now())
                .build();

        assertThrows(IllegalStateException.class, task::markAsStarted);
    }
}
