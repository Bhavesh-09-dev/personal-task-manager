package com.bhavesh.taskmanager.service;

import com.bhavesh.taskmanager.entity.Task;
import com.bhavesh.taskmanager.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * TaskService - contains all the business logic for managing tasks.
 * The controller calls this service; the service talks to the repository.
 */
@Service
public class TaskService {

    // Spring auto-injects the TaskRepository
    @Autowired
    private TaskRepository taskRepository;

    /**
     * Get all tasks from the database.
     */
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    /**
     * Save a new task to the database.
     * Status is set to "Pending" by default in the entity constructor.
     */
    public void saveTask(Task task) {
        // Ensure status is always set before saving
        if (task.getStatus() == null || task.getStatus().isEmpty()) {
            task.setStatus("Pending");
        }
        taskRepository.save(task);
    }

    /**
     * Delete a task by its ID.
     */
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    /**
     * Toggle task status between "Pending" and "Completed".
     * If status is Pending → set to Completed, and vice versa.
     */
    public void toggleTaskStatus(Long id) {
        // Find the task by ID (throws exception if not found)
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

        // Flip the status
        if ("Pending".equals(task.getStatus())) {
            task.setStatus("Completed");
        } else {
            task.setStatus("Pending");
        }

        // Save updated task
        taskRepository.save(task);
    }

    /**
     * Get total number of tasks.
     */
    public long getTotalTasks() {
        return taskRepository.count();
    }

    /**
     * Get number of completed tasks.
     */
    public long getCompletedTasks() {
        return taskRepository.countByStatus("Completed");
    }

    /**
     * Get number of pending tasks.
     */
    public long getPendingTasks() {
        return taskRepository.countByStatus("Pending");
    }

}
