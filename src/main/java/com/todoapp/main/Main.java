package com.todoapp.main;

import com.todoapp.controller.TaskController;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // pass scanner to controller
        TaskController controller = new TaskController(sc);

        while (true) {

            System.out.println("\n===== TO DO APPLICATION =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Update Task Status");
            System.out.println("4. Generate Report");
            System.out.println("5. Delete Task");
            System.out.println("6. Search Task");
            System.out.println("7. Exit");

            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();   // clear buffer

            switch (choice) {

                case 1:
                    controller.addTask();
                    break;

                case 2:
                    controller.viewTasks();
                    break;

                case 3:
                    controller.updateStatus();
                    break;

                case 4:
                    controller.generateReport();
                    break;

                case 5:
                    controller.deleteTask();
                    break;

                case 6:
                    controller.searchTask();
                    break;

                case 7:
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}