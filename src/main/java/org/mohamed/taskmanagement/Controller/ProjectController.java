package org.mohamed.taskmanagement.Controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.mohamed.taskmanagement.DTO.*;
import org.mohamed.taskmanagement.Domain.CreateProjectRequest;
import org.mohamed.taskmanagement.Domain.UpdateProjectRequest;
import org.mohamed.taskmanagement.Entities.Project;
import org.mohamed.taskmanagement.Mapper.ProjectMapper;
import org.mohamed.taskmanagement.Service.ProjectService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping(path = "api/v1/projects")
@RequiredArgsConstructor
public class ProjectController {


    private final ProjectMapper projectMapper;
    private final ProjectService projectService;


    @PostMapping
    public ResponseEntity<CreateProjectResponseDto> createProject(
            @Valid @RequestBody CreateProjectRequestDto createProjectRequestDto
    ) {

        CreateProjectRequest createProjectRequest = projectMapper.fromCreateProjectRequestDto(createProjectRequestDto);


        Project createdProject = projectService.createProject(createProjectRequest);

        CreateProjectResponseDto createProjectResponseDto = projectMapper.toCreateProjectResponseDto(createdProject);

        return new ResponseEntity<>(createProjectResponseDto, HttpStatus.CREATED);


    }

    @GetMapping
    public ResponseEntity<Page<ListProjectResponseDto>> listProjects(
            Pageable pageable
    ) {

        Page<Project> projects = projectService.listProject(pageable);


        return ResponseEntity.ok(projects.map(projectMapper::toListProjectResponseDto));


    }

    @GetMapping(path = "/{projectId}")
    public ResponseEntity<GetProjectResponseDto> getProject(@PathVariable UUID projectId) {



      Project project =  projectService.getProject(projectId);

        GetProjectResponseDto getProjectResponseDto = projectMapper.toGetProjectDetailsResponseDto(project);


        return ResponseEntity.ok(getProjectResponseDto);


    }



    @DeleteMapping(path = "/{projectId}")
    public ResponseEntity<Void> deleteProject(@PathVariable UUID projectId){

        projectService.deleteProject(projectId);


        return ResponseEntity.noContent().build();


    }

    @PutMapping(path = "/{projectId}")
    public ResponseEntity<UpdateProjectResponseDto> updateProject(@PathVariable UUID projectId
    , @Valid @RequestBody UpdateProjectRequestDto updateProjectRequestDto

    ){

        UpdateProjectRequest updateProjectRequest = projectMapper.fromUpdateProjectRequestDto(updateProjectRequestDto);

        Project updatedProject = projectService.updateProject(projectId,updateProjectRequest);


            UpdateProjectResponseDto updateProjectResponseDto = projectMapper.toUpdateProjectResponseDto(updatedProject);

            return ResponseEntity.ok(updateProjectResponseDto);


    }


}
