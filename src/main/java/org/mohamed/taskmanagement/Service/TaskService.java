package org.mohamed.taskmanagement.Service;

import org.mohamed.taskmanagement.DTO.CreateProjectRequestDto;
import org.mohamed.taskmanagement.DTO.CreateTaskRequestDto;
import org.mohamed.taskmanagement.Domain.CreateTaskRequest;
import org.mohamed.taskmanagement.Entities.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskService {

    Task getTask (UUID taskId);

    Page<Task> listTask(Pageable pageable);

    Task createTask(CreateTaskRequest createTaskRequest);




}
