package com.zorro.taskmanagement.repository;

import com.zorro.taskmanagement.entity.AppUser;
import com.zorro.taskmanagement.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, UUID> {

    List<Task> findByOwnerOrderByCreatedAtDesc(AppUser owner);

    Optional<Task> findByIdAndOwner(UUID id, AppUser owner);
}
