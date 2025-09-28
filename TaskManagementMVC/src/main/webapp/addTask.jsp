<%@ page import="java.util.*,com.beans.User,com.daos.UserDao" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    if (!"management".equals(user.getRole())) {
        response.sendRedirect("studentHome.jsp");
        return;
    }

    UserDao udao = new UserDao();
    List<User> students = udao.getAllStudents(); // method to get only students
%>
<!DOCTYPE html>
<html>
<head>
    <title>Add Task</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow p-4">
                <h3 class="text-center mb-4">Assign New Task</h3>

                <form action="TaskController" method="post">
                    <input type="hidden" name="action" value="add">

                    <div class="mb-3">
                        <label class="form-label">Title</label>
                        <input type="text" name="title" class="form-control" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Description</label>
                        <textarea name="description" class="form-control" rows="3" required></textarea>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Assign To (Student)</label>
                        <select name="assignedTo" class="form-select" required>
                            <option value="">-- Select Student --</option>
                            <% for (User stu : students) { %>
                                <option value="<%= stu.getId() %>"><%= stu.getUsername() %></option>
                            <% } %>
                        </select>
                    </div>

                    <div class="d-flex justify-content-between">
                        <button type="submit" class="btn btn-primary">Assign Task</button>
                        <a href="managementHome.jsp" class="btn btn-secondary">Cancel</a>
                    </div>
                </form>

            </div>
        </div>
    </div>
</div>
</body>
</html>
