package org.mohamed.taskmanagement.Service.Impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.mohamed.taskmanagement.DTO.UpdateProjectRequestDto;
import org.mohamed.taskmanagement.Domain.CreateProjectRequest;
import org.mohamed.taskmanagement.Domain.UpdateProjectRequest;
import org.mohamed.taskmanagement.Entities.Project;
import org.mohamed.taskmanagement.Entities.Task;
import org.mohamed.taskmanagement.Expection.ProjectNotFoundException;
import org.mohamed.taskmanagement.Expection.ProjectUpdateNotFoundException;
import org.mohamed.taskmanagement.Repository.ProjectRepository;
import org.mohamed.taskmanagement.Service.ProjectService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl  implements ProjectService {

    private final ProjectRepository projectRepository;


    @Override
    @Transactional
    public Project createProject(CreateProjectRequest projectRequest) {

        Project createdProject = new Project();

        List<Task> tasks = projectRequest.getTasks() != null
                ? projectRequest.getTasks().stream()
                .map(task -> {
                    Task taskToCreate = new Task();
                    taskToCreate.setTitle(task.getTitle());
                    taskToCreate.setDescription(task.getDescription());
                    taskToCreate.setPriority(task.getPriority());
                    taskToCreate.setStatus(task.getStatus());
                    taskToCreate.setDueDate(task.getDueDate());
                    taskToCreate.setProject(createdProject);
                    return taskToCreate;
                })
                .toList()
                : List.of();


        createdProject.setName(projectRequest.getName());
        createdProject.setDescription(projectRequest.getDescription());
        createdProject.setStart(projectRequest.getStart());
        createdProject.setEnd(projectRequest.getEnd());
        createdProject.setTasks(tasks);


        return projectRepository.save(createdProject);


    }

    @Override
    @Transactional
    public Page<Project> listProject(Pageable pageable) {
        return projectRepository.findAll(pageable);
    }

    @Override
    public Project getProject(UUID projectId) {
        return projectRepository.findById(projectId).orElseThrow(()-> new ProjectNotFoundException(String.format("Project with ID %s does not exist",projectId)));
    }

    @Override
    public Project updateProject(UUID projectId, UpdateProjectRequest updateProjectRequest) {
//        if(null == updateProjectRequest.getId()){
//            throw new ProjectUpdateNotFoundException("Project ID Cannot be null");
//        }
//        if(!projectId.equals(updateProjectRequest.getId())){
//            throw new ProjectUpdateNotFoundException("Cannot update the ID of a project");
//
//        }


        Project exsitingProject = projectRepository.findById(projectId).
                orElseThrow(()-> new ProjectNotFoundException(String.format("Project with ID %s does not exit", projectId)));

        exsitingProject.setName(updateProjectRequest.getName());
        exsitingProject.setStart(updateProjectRequest.getStart());
        exsitingProject.setEnd(updateProjectRequest.getEnd());
        exsitingProject.setDescription(updateProjectRequest.getDescription());


        return projectRepository.save(exsitingProject);






    }

    @Override
    public void deleteProject(UUID projectId) {

        projectRepository.deleteById(projectId);

    }
}
