package org.mohamed.taskmanagement.Service;

import org.mohamed.taskmanagement.Domain.CreateTaskRequest;
import org.mohamed.taskmanagement.Domain.UpdateTaskRequest;
import org.mohamed.taskmanagement.Entities.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface TaskService {

    Task getTask (UUID taskId);

    Page<Task> listTask(Pageable pageable);

    Task createTask(CreateTaskRequest createTaskRequest);

    void deleteTask(UUID taskId);

    Task updateTask(UUID taskId , UpdateTaskRequest updateTaskRequest);




}
