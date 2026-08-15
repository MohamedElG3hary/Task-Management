package org.mohamed.taskmanagement.DTO;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class UpdateProjectRequestDto {

    private String name;



    private String description;


    private List<@Valid CreateTaskRequestDto> tasks = new ArrayList<>();


}
