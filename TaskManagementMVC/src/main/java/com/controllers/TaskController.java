package com.controllers;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.beans.Task;
import com.daos.TaskDao;

@WebServlet("/TaskController")
public class TaskController extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        processRequest(req, res);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        processRequest(req, res);
    }

    private void processRequest(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        String action = req.getParameter("action");
        TaskDao dao = new TaskDao();

        try {
            if ("add".equals(action)) {
                // Only management can add
                Task t = new Task();
                t.setTitle(req.getParameter("title"));
                t.setDescription(req.getParameter("description"));
                t.setAssignedTo(Integer.parseInt(req.getParameter("assignedTo")));
                t.setStatus("Pending");
                dao.addTask(t);
                res.sendRedirect("managementHome.jsp");

            } else if ("delete".equals(action)) {
                // Management delete
                int id = Integer.parseInt(req.getParameter("id"));
                dao.deleteTask(id);
                res.sendRedirect("managementHome.jsp");

            } else if ("update".equals(action)) {
                // Management update
                Task t = new Task();
                t.setId(Integer.parseInt(req.getParameter("id")));
                t.setTitle(req.getParameter("title"));
                t.setDescription(req.getParameter("description"));
                t.setAssignedTo(Integer.parseInt(req.getParameter("assignedTo")));
                t.setStatus(req.getParameter("status"));
                dao.updateTask(t);
                res.sendRedirect("managementHome.jsp");

            } else if ("view".equals(action)) {
                // Student view (forward to JSP)
                req.getRequestDispatcher("viewTasks.jsp").forward(req, res);
            }

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("error.jsp");
        }
    }
}
