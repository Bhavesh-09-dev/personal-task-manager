package com.bhavesh.taskmanager.repository;

import com.bhavesh.taskmanager.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * TaskRepository - handles all database operations for Task.
 * Spring Data JPA provides built-in CRUD methods automatically.
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    /**
     * Find all tasks that match a given status.
     * Spring Data JPA auto-generates the query from the method name.
     *
     * @param status "Pending" or "Completed"
     * @return list of matching tasks
     */
    List<Task> findByStatus(String status);

    /**
     * Count how many tasks have a given status.
     *
     * @param status "Pending" or "Completed"
     * @return count of tasks with that status
     */
    long countByStatus(String status);

}
