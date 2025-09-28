<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="TaskController" method="post">
    ID: <input type="text" name="id"><br>
    Title: <input type="text" name="title"><br>
    Description: <input type="text" name="description"><br>
    Status: <select name="status">
        <option value="Pending">Pending</option>
        <option value="Completed">Completed</option>
    </select><br>
    <input type="hidden" name="action" value="update">
    <button type="submit">Update Task</button>
</form>

</body>
</html>