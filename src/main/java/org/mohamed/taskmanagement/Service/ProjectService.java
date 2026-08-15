package org.mohamed.taskmanagement.Service;

import org.mohamed.taskmanagement.DTO.UpdateProjectRequestDto;
import org.mohamed.taskmanagement.Domain.CreateProjectRequest;
import org.mohamed.taskmanagement.Domain.UpdateProjectRequest;
import org.mohamed.taskmanagement.Entities.Project;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

public interface ProjectService {



        Project createProject(CreateProjectRequest projectRequest);

        Page<Project> listProject(Pageable pageable);

        Project getProject(UUID projectId);

       Project updateProject(UUID projectId , UpdateProjectRequest updateProjectRequest);

        void deleteProject(UUID projectId);









}
