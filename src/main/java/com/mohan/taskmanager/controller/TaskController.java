package com.mohan.taskmanager.controller;

import com.mohan.taskmanager.dto.TaskRequest;
import com.mohan.taskmanager.model.Task;
import com.mohan.taskmanager.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@Tag(name = "Tasks")
@SecurityRequirement(name = "bearerAuth")
public class TaskController {
    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @Operation(summary = "List your tasks")
    @GetMapping
    public List<Task> all(Principal p) { return service.findAll(p.getName()); }

    @Operation(summary = "Get one of your tasks")
    @GetMapping("/{id}")
    public Task one(@PathVariable Long id, Principal p) { return service.findOne(id, p.getName()); }

    @Operation(summary = "Create a task")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task create(@Valid @RequestBody TaskRequest req, Principal p) { return service.create(req, p.getName()); }

    @Operation(summary = "Update one of your tasks")
    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @Valid @RequestBody TaskRequest req, Principal p) {
        return service.update(id, req, p.getName());
    }

    @Operation(summary = "Delete one of your tasks")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, Principal p) { service.delete(id, p.getName()); }
}
