package com.bhavesh.taskmanager.entity;

import jakarta.persistence.*;

/**
 * Task Entity - maps to the 'tasks' table in MySQL.
 * Each task has a title, description, and a status (Pending or Completed).
 */
@Entity
@Table(name = "tasks")
public class Task {

    // Primary key - auto-incremented by the database
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Task title - required field
    @Column(nullable = false)
    private String title;

    // Task description - optional details
    @Column(length = 500)
    private String description;

    // Task status: "Pending" or "Completed"
    @Column(nullable = false)
    private String status;

    // ----------------------
    // Constructors
    // ----------------------

    public Task() {
        // Default constructor required by JPA
        this.status = "Pending"; // New tasks are Pending by default
    }

    public Task(String title, String description, String status) {
        this.title = title;
        this.description = description;
        this.status = status;
    }

    // ----------------------
    // Getters and Setters
    // ----------------------

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
