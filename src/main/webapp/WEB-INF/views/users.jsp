<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="librarymanagement.models.User" %>
<!DOCTYPE html>
<html>
<head>
    <title>Users | Library System</title>
    <link rel="stylesheet" type="text/css" href="style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
</head>
<body>
    <nav class="navbar">
        <h1><i class="fa-solid fa-feather-pointed"></i> The Archives</h1>
        <div class="nav-links">
            <a href="index.jsp">Dashboard</a>
            <a href="users">Users</a>
        </div>
    </nav>

    <div class="container">
        <div style="display:flex; justify-content:space-between; align-items:center;">
            <h2>User Management</h2>
            <a href="users?action=new" class="btn btn-primary">+ New User</a>
        </div>

        <div class="card table-card">
            <table>
                <thead>
                    <tr>
                        <th>Name</th>
                        <th>Email</th>
                        <th>Role</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                    List<User> users = (List<User>) request.getAttribute("users");
                    if (users != null) {
                        for(User u : users) {
                    %>
                    <tr>
                        <td><%= u.getFullname() %></td>
                        <td><%= u.getEmail() %></td>
                        <td><span class="badge badge-type"><%= u.getUserRole() %></span></td>
                        <td>
                            <a href="users?action=edit&id=<%= u.getId() %>" class="btn btn-sm btn-primary">Edit</a>
                            <form action="users" method="post" style="display:inline;" onsubmit="return confirm('Delete user?');">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="id" value="<%= u.getId() %>">
                                <button type="submit" class="btn btn-sm btn-danger">Delete</button>
                            </form>
                        </td>
                    </tr>
                    <% } } %>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>