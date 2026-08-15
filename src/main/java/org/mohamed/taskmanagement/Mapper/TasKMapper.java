package org.mohamed.taskmanagement.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.mohamed.taskmanagement.DTO.*;
import org.mohamed.taskmanagement.Domain.CreateTaskRequest;
import org.mohamed.taskmanagement.Domain.UpdateTaskRequest;
import org.mohamed.taskmanagement.Entities.Task;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TasKMapper {
    CreateTaskRequest fromCreateTaskRequestDto(CreateTaskRequestDto taskRequestDto);

    ListTaskResponseDto toListResponseDto(Task task);



    GetTaskResponseDto toGetTaskResponseDto(Task task);

     CreateTaskResponseDto toCreateTaskResponseDto(Task task);


    UpdateTaskRequest fromUpdateTaskRequestDto(UpdateTaskRequestDto updateTaskResponseDto);

    UpdateTaskResponseDto toUpdateTaskResponseDto(Task task);

}
