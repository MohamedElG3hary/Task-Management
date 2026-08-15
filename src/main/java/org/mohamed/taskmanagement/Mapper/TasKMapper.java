package org.mohamed.taskmanagement.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.mohamed.taskmanagement.DTO.CreateTaskRequestDto;
import org.mohamed.taskmanagement.DTO.CreateTaskResponseDto;
import org.mohamed.taskmanagement.DTO.GetTaskResponseDto;
import org.mohamed.taskmanagement.DTO.ListTaskResponseDto;
import org.mohamed.taskmanagement.Domain.CreateTaskRequest;
import org.mohamed.taskmanagement.Entities.Task;
import org.springframework.data.domain.Pageable;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TasKMapper {
    CreateTaskRequest fromCreateTaskRequestDto(CreateTaskRequestDto taskRequestDto);

    ListTaskResponseDto toListResponseDto(Task task);



    GetTaskResponseDto toGetTaskResponseDto(Task task);

     CreateTaskResponseDto toCreateTaskResponseDto(Task task);

}
