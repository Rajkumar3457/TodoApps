package com.todoapp.controller;

import com.todoapp.service.TaskService;
import java.util.Scanner;

public class TaskController {

    private TaskService service = new TaskService();
    private Scanner sc;

    // constructor
    public TaskController(Scanner sc) {
        this.sc = sc;
    }

    public void addTask() {

        System.out.print("Enter title: ");
        String title = sc.nextLine();

        System.out.print("Enter description: ");
        String desc = sc.nextLine();

        service.addTask(title, desc);
    }

    public void viewTasks() {
        service.viewTasks();
    }

    public void updateStatus() {

        System.out.print("Enter Task ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Status (DONE / DOING / YET_TO_DO): ");
        String status = sc.nextLine();

        service.updateStatus(id, status);
    }

    public void deleteTask() {

        System.out.print("Enter Task ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        service.deleteTask(id);
    }

    public void searchTask() {

        System.out.print("Enter Task ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        service.searchTask(id);
    }

    public void generateReport() {
        service.report();
    }
}