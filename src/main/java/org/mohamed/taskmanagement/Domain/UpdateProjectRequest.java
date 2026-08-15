package org.mohamed.taskmanagement.Domain;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateProjectRequest {

    UUID id;


    private String name;



    private String description;

    @Valid
    private List<CreateTaskRequest> tasks ;

    private LocalDateTime start;

    private LocalDateTime end;



}
