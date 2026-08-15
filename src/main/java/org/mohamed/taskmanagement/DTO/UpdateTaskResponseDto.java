package org.mohamed.taskmanagement.DTO;

import lombok.*;
import org.mohamed.taskmanagement.Enums.TaskPriority;
import org.mohamed.taskmanagement.Enums.TaskStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter

public class UpdateTaskResponseDto {


    private UUID id;


    private String title;


    private String description;

    private TaskStatus status;

    private TaskPriority priority;

    private LocalDate dueDate;


    private LocalDateTime createdAt ;

    private LocalDateTime updatedAt;


}
