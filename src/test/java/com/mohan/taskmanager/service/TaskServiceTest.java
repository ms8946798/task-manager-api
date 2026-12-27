package com.mohan.taskmanager.service;

import com.mohan.taskmanager.dto.TaskRequest;
import com.mohan.taskmanager.model.Task;
import com.mohan.taskmanager.model.TaskStatus;
import com.mohan.taskmanager.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {
    @Mock TaskRepository repo;
    @InjectMocks TaskService service;

    @Test void createAssignsOwnerAndDefaultStatus() {
        when(repo.save(any(Task.class))).thenAnswer(i -> i.getArgument(0));
        Task t = service.create(new TaskRequest("Write docs", null, null), "mohan");
        assertEquals("mohan", t.getOwner());
        assertEquals(TaskStatus.TODO, t.getStatus());
    }

    @Test void cannotReadSomeoneElsesTask() {
        when(repo.findByIdAndOwner(1L, "other")).thenReturn(Optional.empty());
        assertThrows(ResponseStatusException.class, () -> service.findOne(1L, "other"));
    }

    @Test void cannotDeleteSomeoneElsesTask() {
        when(repo.findByIdAndOwner(1L, "other")).thenReturn(Optional.empty());
        assertThrows(ResponseStatusException.class, () -> service.delete(1L, "other"));
        verify(repo, never()).delete(any());
    }
}
