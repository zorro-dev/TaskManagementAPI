package com.zorro.taskmanagement.dto;

import com.zorro.taskmanagement.entity.Task;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskRequest {

    @NotBlank(message = "Title is required")
    @Size(max = 120, message = "Title must not exceed 120 characters")
    private String title;

    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    private String description;

    private Task.TaskStatus status;

    private Task.TaskPriority priority;

    @FutureOrPresent(message = "Due date must be today or a future date")
    private LocalDate dueDate;
}
