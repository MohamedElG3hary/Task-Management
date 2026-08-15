package org.mohamed.taskmanagement.Repository;

import org.mohamed.taskmanagement.Entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, UUID> {
}
