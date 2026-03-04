package com.todoapp.model;

public class Task {

    private int id;
    private String title;
    private String description;
    private TaskStatus status;

    // Default Constructor
    public Task() {
    }

    // Parameterized Constructor
    public Task(int id, String title, String description, TaskStatus status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
    }

    // Getter for id
    public int getId() {
        return id;
    }

    // Setter for id
    public void setId(int id) {
        this.id = id;
    }

    // Getter for title
    public String getTitle() {
        return title;
    }

    // Setter for title
    public void setTitle(String title) {
        this.title = title;
    }

    // Getter for description
    public String getDescription() {
        return description;
    }

    // Setter for description
    public void setDescription(String description) {
        this.description = description;
    }

    // Getter for status
    public TaskStatus getStatus() {
        return status;
    }

    // Setter for status
    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    // toString method (useful for printing task)
    @Override
    public String toString() {
        return id + " | " + title + " | " + description + " | " + status;
    }
}