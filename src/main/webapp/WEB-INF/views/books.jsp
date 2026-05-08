<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="librarymanagement.models.Book" %>
<!DOCTYPE html>
<html>
<head>
    <title>Books | Library System</title>
    <link rel="stylesheet" type="text/css" href="style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
</head>
<body>
    <nav class="navbar">
        <h1><i class="fa-solid fa-feather-pointed"></i> The Archives</h1>
        <div class="nav-links">
            <a href="index.jsp">Dashboard</a>
            <a href="books">Books</a>
            <a href="borrows">Borrows</a>
        </div>
    </nav>

    <div class="container">
        <div style="display:flex; justify-content:space-between; align-items:center;">
            <h2>Book Catalog</h2>
            <a href="books?action=new" class="btn btn-primary">+ New Book</a>
        </div>

        <div class="card table-card">
            <table>
                <thead>
                    <tr>
                        <th>Title</th>
                        <th>Author</th>
                        <th>Category</th>
                        <th>Qty</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                    List<Book> books = (List<Book>) request.getAttribute("books");
                    if (books != null) {
                        for(Book b : books) {
                    %>
                    <tr>
                        <td><%= b.getTitle() %></td>
                        <td><%= b.getAuthor() %></td>
                        <td><span class="badge badge-type"><%= b.getCategory() %></span></td>
                        <td><%= b.getQuantity() %></td>
                        <td>
                            <a href="books?action=edit&id=<%= b.getId() %>" class="btn btn-sm btn-primary">Edit</a>
                            
                            <form action="books" method="post" style="display:inline;" onsubmit="return confirm('Delete this book?');">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="id" value="<%= b.getId() %>">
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