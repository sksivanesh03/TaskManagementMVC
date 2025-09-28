<%@ page import="com.beans.User" %>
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
%>
<!DOCTYPE html>
<html>
<head>
    <title>Management Home</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow p-4">
        <h2 class="mb-4">Welcome, <%= user.getUsername() %> </h2>
        <h5 class="text-muted">Role: Management</h5>
        <hr>

        <div class="list-group">
            <a href="addTask.jsp" class="list-group-item list-group-item-action">
                 Assign New Task
            </a>
            <a href="viewTasks.jsp" class="list-group-item list-group-item-action">
                 View All Tasks
            </a>
            <a href="logout.jsp" class="list-group-item list-group-item-action text-danger">
                 Logout
            </a>
        </div>
    </div>
</div>

</body>
</html>
