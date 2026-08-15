package org.mohamed.taskmanagement.DTO;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.mohamed.taskmanagement.Enums.TaskPriority;
import org.mohamed.taskmanagement.Enums.TaskStatus;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class UpdateTaskStatusRequestDto {


    @NotBlank(message = "Title Cannot Empty")
    private String title;

    @NotBlank(message = "Description Cannot Empty")
    private String description;


    @NotNull(message = "Status must be provided")
    private TaskStatus status;


    @NotNull(message = "Priority must be provided")
    private TaskPriority priority;

    private LocalDate dueDate;


}
