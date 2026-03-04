package com.todoapp.service;

import com.todoapp.model.Task;
import com.todoapp.model.TaskStatus;
import com.todoapp.repository.TaskRepository;

import java.util.List;

public class TaskService {

    private TaskRepository repo = new TaskRepository();

    // ADD TASK
    public void addTask(String title, String desc) {

        Task task = new Task();
        task.setTitle(title);
        task.setDescription(desc);
        task.setStatus(TaskStatus.YET_TO_DO);

        repo.addTask(task);
    }

    // VIEW ALL TASKS
    public void viewTasks() {

        List<Task> tasks = repo.getAllTasks();

        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        for (Task t : tasks) {

            System.out.println(
                    t.getId() + " | " +
                            t.getTitle() + " | " +
                            t.getDescription() + " | " +
                            t.getStatus()
            );
        }
    }

    // UPDATE TASK STATUS
    public void updateStatus(int id, String status) {
        repo.updateStatus(id, status);
    }

    // DELETE TASK
    public void deleteTask(int id) {
        repo.deleteTask(id);
    }

    // SEARCH TASK
    public void searchTask(int id) {
        repo.searchTask(id);
    }

    // GENERATE REPORT
    public void report() {
        repo.generateReport();
    }
}