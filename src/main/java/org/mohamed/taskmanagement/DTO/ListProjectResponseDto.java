package org.mohamed.taskmanagement.DTO;

import lombok.*;
import org.mohamed.taskmanagement.Entities.Task;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Data
public class ListProjectResponseDto {

    private UUID id ;

    private String name;

    private String description;

    private List<ListTaskResponseDto> tasks ;

    private LocalDateTime start ;


    private LocalDateTime end;



}
