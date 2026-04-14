package com.zorro.taskmanagement.service;

import com.zorro.taskmanagement.dto.TaskRequest;
import com.zorro.taskmanagement.dto.TaskResponse;
import com.zorro.taskmanagement.entity.AppUser;
import com.zorro.taskmanagement.entity.Task;
import com.zorro.taskmanagement.exception.ResourceNotFoundException;
import com.zorro.taskmanagement.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    @Transactional
    public TaskResponse createTask(TaskRequest request, AppUser currentUser) {
        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(request.getStatus() != null ? request.getStatus() : Task.TaskStatus.TODO)
                .priority(request.getPriority() != null ? request.getPriority() : Task.TaskPriority.MEDIUM)
                .dueDate(request.getDueDate())
                .owner(currentUser)
                .build();

        return mapToResponse(taskRepository.save(task));
    }

    public List<TaskResponse> getMyTasks(AppUser currentUser) {
        return taskRepository.findByOwnerOrderByCreatedAtDesc(currentUser)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<TaskResponse> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public TaskResponse getMyTaskById(UUID id, AppUser currentUser) {
        Task task = findOwnedTask(id, currentUser);
        return mapToResponse(task);
    }

    @Transactional
    public TaskResponse updateTask(UUID id, TaskRequest request, AppUser currentUser) {
        Task task = findOwnedTask(id, currentUser);

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus() != null ? request.getStatus() : task.getStatus());
        task.setPriority(request.getPriority() != null ? request.getPriority() : task.getPriority());
        task.setDueDate(request.getDueDate());

        return mapToResponse(taskRepository.save(task));
    }

    @Transactional
    public void deleteTask(UUID id, AppUser currentUser) {
        Task task = findOwnedTask(id, currentUser);
        taskRepository.delete(task);
    }

    private Task findOwnedTask(UUID id, AppUser currentUser) {
        return taskRepository.findByIdAndOwner(id, currentUser)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
    }

    private TaskResponse mapToResponse(Task task) {
        TaskResponse response = new TaskResponse();
        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setStatus(task.getStatus());
        response.setPriority(task.getPriority());
        response.setDueDate(task.getDueDate());
        response.setOwnerId(task.getOwner().getId());
        response.setOwnerUsername(task.getOwner().getUsername());
        response.setCreatedAt(task.getCreatedAt());
        response.setUpdatedAt(task.getUpdatedAt());
        return response;
    }
}
