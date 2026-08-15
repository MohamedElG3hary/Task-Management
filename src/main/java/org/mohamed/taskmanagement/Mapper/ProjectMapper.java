package org.mohamed.taskmanagement.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.mohamed.taskmanagement.DTO.*;
import org.mohamed.taskmanagement.Domain.CreateProjectRequest;
import org.mohamed.taskmanagement.Domain.UpdateProjectRequest;
import org.mohamed.taskmanagement.Entities.Project;


@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProjectMapper {


    CreateProjectRequest fromCreateProjectRequestDto (CreateProjectRequestDto createProjectRequestDto);

    CreateProjectResponseDto toCreateProjectResponseDto(Project project);

   ListProjectResponseDto toListProjectResponseDto (Project project);


   UpdateProjectRequest fromUpdateProjectRequestDto(UpdateProjectRequestDto updateProjectRequestDto);

    UpdateProjectResponseDto toUpdateProjectResponseDto(Project updatedProject);


    GetProjectResponseDto toGetProjectDetailsResponseDto(Project project);


}
