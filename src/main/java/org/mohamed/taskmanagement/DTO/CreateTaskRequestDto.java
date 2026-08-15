package org.mohamed.taskmanagement.DTO;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.mohamed.taskmanagement.Enums.TaskPriority;
import org.mohamed.taskmanagement.Enums.TaskStatus;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter

public class CreateTaskRequestDto {


    @NotBlank(message = "Title of task must be required")
    private String title;

    @NotBlank(message = "Description of task must be required")
    private String description;

    @NotNull(message = "Status of task must be required")
    private TaskStatus status;

    @NotNull(message = "Priority of task must be required")
    private TaskPriority priority;

    @FutureOrPresent(message = "Due date cannot be in the past")
    private LocalDate dueDate;


}
