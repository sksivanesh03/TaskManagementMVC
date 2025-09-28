<%@ page import="com.beans.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    if (!"student".equals(user.getRole())) {
        response.sendRedirect("managementHome.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Student Home</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow p-4">
        <h2 class="mb-4">Welcome, <%= user.getUsername() %> </h2>
        <h5 class="text-muted">Role: Student</h5>
        <hr>

        <div class="list-group">
            <a href="viewTasks.jsp" class="list-group-item list-group-item-action">
                 View My Tasks
            </a>
            <a href="logout.jsp" class="list-group-item list-group-item-action text-danger">
                 Logout
            </a>
        </div>
    </div>
</div>

</body>
</html>
