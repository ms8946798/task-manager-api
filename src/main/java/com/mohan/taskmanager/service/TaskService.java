package com.mohan.taskmanager.service;

import com.mohan.taskmanager.dto.TaskRequest;
import com.mohan.taskmanager.model.Task;
import com.mohan.taskmanager.repository.TaskRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public List<Task> findAll(String owner) {
        return repo.findByOwner(owner);
    }

    public Task findOne(Long id, String owner) {
        return repo.findByIdAndOwner(id, owner)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));
    }

    public Task create(TaskRequest req, String owner) {
        Task task = new Task();
        task.setOwner(owner);
        return repo.save(apply(task, req));
    }

    public Task update(Long id, TaskRequest req, String owner) {
        return repo.save(apply(findOne(id, owner), req));
    }

    public void delete(Long id, String owner) {
        repo.delete(findOne(id, owner));
    }

    private Task apply(Task task, TaskRequest req) {
        task.setTitle(req.title());
        task.setDescription(req.description());
        if (req.status() != null) task.setStatus(req.status());
        return task;
    }
}
