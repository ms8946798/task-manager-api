package com.mohan.taskmanager.repository;

import com.mohan.taskmanager.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByOwner(String owner);
    Optional<Task> findByIdAndOwner(Long id, String owner);
}
