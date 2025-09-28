<%@ page import="java.util.*,com.beans.Task,com.daos.TaskDao,com.beans.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    TaskDao dao = new TaskDao();
    List<Task> tasks = null;

    if ("management".equals(user.getRole())) {
        tasks = dao.getAllTasks();   // show all
    } else {
        tasks = dao.getTasksByStudent(user.getId());  // only own
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Task List</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
<div class="container mt-5">
    <div class="card shadow p-4">
        <h3 class="mb-4">Task List</h3>
        <table class="table table-bordered table-striped table-hover">
            <thead class="table-dark">
                <tr>
                    <th>ID</th>
                    <th>Title</th>
                    <th>Description</th>
                    <th>Status</th>
                    <% if ("management".equals(user.getRole())) { %>
                        <th>Assigned To</th>
                        <th>Actions</th>
                    <% } %>
                </tr>
            </thead>
            <tbody>
            <% for (Task t : tasks) { %>
                <tr>
                    <td><%= t.getId() %></td>
                    <td><%= t.getTitle() %></td>
                    <td><%= t.getDescription() %></td>
                    <td><%= t.getStatus() %></td>
                    <% if ("management".equals(user.getRole())) { %>
                        <td><%= t.getAssignedTo() %></td>
                        <td>
                            <a href="updateTask.jsp?id=<%=t.getId()%>" class="btn btn-sm btn-warning">Update</a>
                            <a href="TaskController?action=delete&id=<%=t.getId()%>" class="btn btn-sm btn-danger">Delete</a>
                        </td>
                    <% } %>
                </tr>
            <% } %>
            </tbody>
        </table>

        <a href="<%= "management".equals(user.getRole()) ? "managementHome.jsp" : "studentHome.jsp" %>" class="btn btn-secondary mt-3">Back</a>
    </div>
</div>
</body>
</html>
