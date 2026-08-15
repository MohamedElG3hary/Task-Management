package org.mohamed.taskmanagement.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.mohamed.taskmanagement.DTO.*;
import org.mohamed.taskmanagement.Domain.CreateTaskRequest;
import org.mohamed.taskmanagement.Domain.UpdateTaskRequest;
import org.mohamed.taskmanagement.Entities.Task;
import org.mohamed.taskmanagement.Mapper.TasKMapper;
import org.mohamed.taskmanagement.Service.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(path = "api/v1/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    private final TasKMapper tasKMapper;

    @GetMapping
    public Page<ListTaskResponseDto> listTasks(
            Pageable pageable
    ){
        return taskService.listTask(pageable).map(tasKMapper::toListResponseDto);


    }

    @GetMapping(path = "/{taskId}")
    public ResponseEntity<GetTaskResponseDto> getTask(
            @PathVariable UUID taskId

            ){

        Task task = taskService.getTask(taskId);

        GetTaskResponseDto getTaskResponseDto = tasKMapper.toGetTaskResponseDto(task);

        return new ResponseEntity<>(getTaskResponseDto,HttpStatus.OK);


    }

    @PostMapping
    public ResponseEntity<CreateTaskResponseDto> createTask(
            @Valid @RequestBody CreateTaskRequestDto createTaskRequestDto
            ) {

        CreateTaskRequest createTaskRequest = tasKMapper.fromCreateTaskRequestDto(createTaskRequestDto);

        Task CreatedTask =taskService.createTask(createTaskRequest);

        CreateTaskResponseDto createTaskResponseDto = tasKMapper.toCreateTaskResponseDto(CreatedTask);

        return new ResponseEntity<>(createTaskResponseDto, HttpStatus.CREATED);


    }



    @DeleteMapping(path = "/{projectId}")
    public ResponseEntity<Void> deleteTask(@PathVariable UUID projectId){

        taskService.deleteTask(projectId);

        return ResponseEntity.noContent().build();



    }


    @PutMapping(path = "/{taskId}")
    public ResponseEntity<UpdateTaskResponseDto> updateTask(@PathVariable UUID taskId
    , @Valid @RequestBody UpdateTaskRequestDto updateTaskRequestDto )
    {

        UpdateTaskRequest updateTaskRequest = tasKMapper.fromUpdateTaskRequestDto(updateTaskRequestDto);

        Task task = taskService.updateTask(taskId,updateTaskRequest);



        UpdateTaskResponseDto updateTaskResponseDto = tasKMapper.toUpdateTaskResponseDto(task);

        return ResponseEntity.ok(updateTaskResponseDto);


    }







}
