package org.mohamed.taskmanagement.Domain;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDateTime;
import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateProjectRequest {

    @NotBlank(message = "Name Cannot Empty")
    private String name;



    @NotBlank(message = "Description Cannot Empty")
    private String description;

    @NotEmpty(message = "At least One Task is required")
    @Valid
    private List<CreateTaskRequest> tasks ;

    private LocalDateTime start;

    private LocalDateTime end;



}
