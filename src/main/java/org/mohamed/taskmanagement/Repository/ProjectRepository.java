package org.mohamed.taskmanagement.Repository;

import org.mohamed.taskmanagement.Entities.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ProjectRepository extends JpaRepository<Project, UUID> {


    Optional<Project> findById(UUID id);
    
}
