package com.bhavesh.taskmanager.controller;

import com.bhavesh.taskmanager.entity.Task;
import com.bhavesh.taskmanager.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * TaskController - handles all HTTP requests and maps them to views.
 * Uses @Controller (not @RestController) because we return HTML pages via Thymeleaf.
 */
@Controller
public class TaskController {

    // Spring auto-injects the TaskService
    @Autowired
    private TaskService taskService;

    /**
     * HOME / DASHBOARD
     * URL: GET /
     * Shows stats: total, completed, pending tasks + the full task list.
     */
    @GetMapping("/")
    public String dashboard(Model model) {
        // Add stats to the model (accessible in Thymeleaf as ${totalTasks}, etc.)
        model.addAttribute("totalTasks", taskService.getTotalTasks());
        model.addAttribute("completedTasks", taskService.getCompletedTasks());
        model.addAttribute("pendingTasks", taskService.getPendingTasks());

        // Add the full list of tasks
        model.addAttribute("tasks", taskService.getAllTasks());

        return "dashboard"; // renders src/main/resources/templates/dashboard.html
    }

    /**
     * SHOW ADD TASK FORM
     * URL: GET /add-task
     * Displays the form to add a new task.
     */
    @GetMapping("/add-task")
    public String showAddTaskForm(Model model) {
        // Pass an empty Task object so Thymeleaf can bind form fields
        model.addAttribute("task", new Task());
        return "add-task"; // renders src/main/resources/templates/add-task.html
    }

    /**
     * SAVE NEW TASK
     * URL: POST /save-task
     * Receives form data, saves it to the database, then redirects to dashboard.
     */
    @PostMapping("/save-task")
    public String saveTask(@ModelAttribute Task task) {
        taskService.saveTask(task);
        return "redirect:/"; // go back to dashboard after saving
    }

    /**
     * TOGGLE TASK STATUS (Mark as Completed / Pending)
     * URL: GET /toggle/{id}
     * Flips the status of the task with the given ID.
     */
    @GetMapping("/toggle/{id}")
    public String toggleStatus(@PathVariable Long id) {
        taskService.toggleTaskStatus(id);
        return "redirect:/"; // go back to dashboard
    }

    /**
     * DELETE TASK
     * URL: GET /delete/{id}
     * Deletes the task with the given ID from the database.
     */
    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "redirect:/"; // go back to dashboard
    }

}
