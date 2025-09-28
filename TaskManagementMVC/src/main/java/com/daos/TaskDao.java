package com.daos;

import java.sql.*;
import java.util.*;
import com.beans.Task;
public class TaskDao {

    // Add Task (Management)
    public boolean addTask(Task t) {
        boolean status = false;
        try {
            Connection con = DBConnector.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO tasks (title, description, assigned_to, status) VALUES (?,?,?,?)");
            ps.setString(1, t.getTitle());
            ps.setString(2, t.getDescription());
            ps.setInt(3, t.getAssignedTo());
            ps.setString(4, t.getStatus());
            status = ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // Get all tasks (Management)
    public List<Task> getAllTasks() {
        List<Task> list = new ArrayList<>();
        try {
            Connection con = DBConnector.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM tasks");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Task t = new Task();
                t.setId(rs.getInt("id"));
                t.setTitle(rs.getString("title"));
                t.setDescription(rs.getString("description"));
                t.setAssignedTo(rs.getInt("assigned_to"));
                t.setStatus(rs.getString("status"));
                list.add(t);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Get tasks assigned to a student (Student view)
    public List<Task> getTasksByStudent(int studentId) {
        List<Task> list = new ArrayList<>();
        try {
            Connection con = DBConnector.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM tasks WHERE assigned_to=?"
            );
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Task t = new Task();
                t.setId(rs.getInt("id"));
                t.setTitle(rs.getString("title"));
                t.setDescription(rs.getString("description"));
                t.setAssignedTo(rs.getInt("assigned_to"));
                t.setStatus(rs.getString("status"));
                list.add(t);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Delete task (Management)
    public boolean deleteTask(int id) {
        boolean status = false;
        try {
            Connection con = DBConnector.getConnection();
            PreparedStatement ps = con.prepareStatement("DELETE FROM tasks WHERE id=?");
            ps.setInt(1, id);
            status = ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // Update task status (Management)
    public boolean updateTask(Task t) {
        boolean status = false;
        try {
            Connection con = DBConnector.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE tasks SET title=?, description=?, assigned_to=?, status=? WHERE id=?"
            );
            ps.setString(1, t.getTitle());
            ps.setString(2, t.getDescription());
            ps.setInt(3, t.getAssignedTo());
            ps.setString(4, t.getStatus());
            ps.setInt(5, t.getId());
            status = ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}
