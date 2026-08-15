package org.mohamed.taskmanagement.Service.Impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.mohamed.taskmanagement.Domain.CreateTaskRequest;
import org.mohamed.taskmanagement.Domain.UpdateTaskRequest;
import org.mohamed.taskmanagement.Entities.Task;
import org.mohamed.taskmanagement.Expection.TaskNotFoundException;
import org.mohamed.taskmanagement.Repository.TaskRepository;
import org.mohamed.taskmanagement.Service.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    @Override
    public Task getTask(UUID taskId) {
        return taskRepository.findById(taskId).orElseThrow(()->new TaskNotFoundException(String.format("Task with ID %s does not exit",taskId)));
    }

    @Override
    public Page<Task> listTask(Pageable pageable) {
        return taskRepository.findAll(pageable);
    }

    @Override
    public Task createTask(CreateTaskRequest createTaskRequest) {

        Task createdTask = new Task();

        createdTask.setTitle(createTaskRequest.getTitle());
        createdTask.setDescription(createTaskRequest.getDescription());
        createdTask.setDueDate(createTaskRequest.getDueDate());
        createdTask.setStatus(createTaskRequest.getStatus());
        createdTask.setPriority(createTaskRequest.getPriority());

        return taskRepository.save(createdTask);


    }

    @Override
    public void deleteTask(UUID taskId) {
        taskRepository.deleteById(taskId);
    }

    @Override
    @Transactional
    public Task updateTask(UUID taskId, UpdateTaskRequest updateTaskRequest) {
        // First CHECK



        Task exisitingTask = taskRepository.findById(taskId).
                orElseThrow(()-> new TaskNotFoundException(String.format("Task with ID %s does not exit", taskId)));

        exisitingTask.setTitle(updateTaskRequest.getTitle());
        exisitingTask.setDescription(updateTaskRequest.getDescription());
        exisitingTask.setStatus(updateTaskRequest.getStatus());
        exisitingTask.setPriority(updateTaskRequest.getPriority());
        exisitingTask.setDueDate(updateTaskRequest.getDueDate());


        return taskRepository.save(exisitingTask);


    }


}
