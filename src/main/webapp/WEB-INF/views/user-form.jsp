<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="librarymanagement.models.User" %>
<% 
    User user = (User) request.getAttribute("user");
    boolean isEdit = (user != null);
%>
<!DOCTYPE html>
<html>
<head>
    <title><%= isEdit ? "Edit User" : "New User" %></title>
    <link rel="stylesheet" type="text/css" href="style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
</head>
<body>
    <nav class="navbar">
        <h1><i class="fa-solid fa-feather-pointed"></i> The Archives</h1>
        <div class="nav-links"><a href="users">Back to Users</a></div>
    </nav>

    <div class="container">
        <div class="card" style="max-width: 500px; margin: 0 auto;">
            <h2><%= isEdit ? "Edit User" : "Create User" %></h2>
            <form action="users" method="post">
                <% if(isEdit) { %>
                    <input type="hidden" name="action" value="update">
                    <input type="hidden" name="id" value="<%= user.getId() %>">
                <% } else { %>
                    <input type="hidden" name="action" value="create">
                <% } %>

                <label>Full Name</label>
                <input type="text" name="fullname" value="<%= isEdit ? user.getFullname() : "" %>" required>

                <label>Email</label>
                <input type="email" name="email" value="<%= isEdit ? user.getEmail() : "" %>" required>

                <label>Password</label>
                <input type="password" name="password" value="<%= isEdit ? user.getPassword() : "" %>" required>

                <label>Role</label>
                <select name="userRole">
                    <option value="BORROWER" <%= (isEdit && "BORROWER".equals(user.getUserRole().toString())) ? "selected" : "" %>>BORROWER</option>
                    <option value="ADMIN" <%= (isEdit && "ADMIN".equals(user.getUserRole().toString())) ? "selected" : "" %>>ADMIN</option>
                </select>

                <button type="submit" class="btn btn-primary">Save User</button>
            </form>
        </div>
    </div>
</body>
</html>