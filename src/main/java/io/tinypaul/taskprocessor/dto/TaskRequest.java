package io.tinypaul.taskprocessor.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskRequest {
    
    @NotBlank(message = "Task name is required.")
    @Size(min=1, max=100, message = "Task name must be between one and characters.")
    private String name;

    @NotBlank(message = "Task type is required.")
    private String type;

    @Size(max=10000, message = "Task payload cannot exceed 10000 characters.")
    private String payload;
}
