package org.mohamed.taskmanagement.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.mohamed.taskmanagement.Enums.TaskStatus;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class UpdateTaskRequestDto {


    @NotNull(message = "Status must be provided")
    private TaskStatus status;

}
