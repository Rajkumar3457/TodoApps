package com.todoapp.repository;

import com.todoapp.db.DBConnection;
import com.todoapp.model.Task;
import com.todoapp.model.TaskStatus;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TaskRepository {

    // ADD TASK
    public void addTask(Task task) {

        String sql = "INSERT INTO tasks(title, description, status) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, task.getTitle());
            ps.setString(2, task.getDescription());
            ps.setString(3, task.getStatus().name());

            ps.executeUpdate();

            System.out.println("Task added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VIEW ALL TASKS
    public List<Task> getAllTasks() {

        List<Task> tasks = new ArrayList<>();

        String sql = "SELECT * FROM tasks";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Task task = new Task();

                task.setId(rs.getInt("id"));
                task.setTitle(rs.getString("title"));
                task.setDescription(rs.getString("description"));
                task.setStatus(TaskStatus.valueOf(rs.getString("status")));

                tasks.add(task);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return tasks;
    }

    // UPDATE TASK STATUS
    public void updateStatus(int id, String status) {

        String sql = "UPDATE tasks SET status=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Task updated successfully!");
            else
                System.out.println("Task ID not found!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE TASK
    public void deleteTask(int id) {

        String sql = "DELETE FROM tasks WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Task deleted successfully!");
            } else {
                System.out.println("Task ID not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SEARCH TASK BY ID
    public void searchTask(int id) {

        String sql = "SELECT * FROM tasks WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("description") + " | " +
                                rs.getString("status")
                );

            } else {
                System.out.println("Task not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // GENERATE REPORT
    public void generateReport() {

        String sql = "SELECT status, COUNT(*) FROM tasks GROUP BY status";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                System.out.println(
                        rs.getString("status") +
                                " : " +
                                rs.getInt("count")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}