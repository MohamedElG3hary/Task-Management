package org.mohamed.taskmanagement.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.mohamed.taskmanagement.Enums.TaskPriority;
import org.mohamed.taskmanagement.Enums.TaskStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class GetTaskResponseDto {


    private UUID id;


    private String title;


    private String description;

    private TaskStatus status;

    private TaskPriority priority;

    private LocalDate dueDate;


    private LocalDateTime createdAt ;

    private LocalDateTime updatedAt;


}
