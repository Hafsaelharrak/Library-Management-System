<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="librarymanagement.models.BookCopy" %>

<!DOCTYPE html>
<html>
<head>
    <title>Book Copies | Library System</title>
    <link rel="stylesheet" type="text/css" href="style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
</head>
<body>

    <nav class="navbar">
        <h1><i class="fa-solid fa-feather-pointed"></i> The Archives</h1>
        <div class="nav-links">
            <a href="index.jsp">Dashboard</a>
            <a href="books">Books</a>
            <a href="book-copies">Book Copies</a>
            <a href="borrows">Borrows</a>
        </div>
    </nav>

    <div class="container">
        <div style="display:flex; justify-content:space-between; align-items:center; margin-bottom: 20px;">
            <h2>Physical Book Copies</h2>
            <a href="book-copies?action=new" class="btn btn-primary">+ New Copy</a>
        </div>

        <div class="card table-card">
            <table>
                <thead>
                    <tr>
                        <th>Book Title</th>
                        <th>Copy Number</th>
                        <th>Status</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                    List<BookCopy> copies = (List<BookCopy>) request.getAttribute("copies");
                    if (copies != null) {
                        for(BookCopy copy : copies) {
                    %>
                    <tr>
                        <td><%= copy.getBook().getTitle() %></td>
                        <td>#<%= copy.getCopyNumber() %></td>
                        <td>
                            <span class="badge" style="background-color: <%= copy.getStatus().toString().equals("AVAILABLE") ? "var(--success)" : "var(--danger)" %>">
                                <%= copy.getStatus() %>
                            </span>
                        </td>
                        <td>
                            <a href="book-copies?action=edit&id=<%= copy.getId() %>" class="btn btn-sm btn-primary">Edit</a>
                            
                            <form action="book-copies" method="post" style="display:inline;" onsubmit="return confirm('Delete this copy?');">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="id" value="<%= copy.getId() %>">
                                <button type="submit" class="btn btn-sm btn-danger">Delete</button>
                            </form>
                        </td>
                    </tr>
                    <% 
                        }
                    } 
                    %>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>