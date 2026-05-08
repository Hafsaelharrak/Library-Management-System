<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="librarymanagement.models.Book" %>
<% 
    Book book = (Book) request.getAttribute("book"); 
    boolean isEdit = (book != null);
%>
<!DOCTYPE html>
<html>
<head>
    <title><%= isEdit ? "Edit Book" : "New Book" %></title>
    <link rel="stylesheet" type="text/css" href="style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
</head>
<body>
    <nav class="navbar">
        <h1><i class="fa-solid fa-feather-pointed"></i> The Archives</h1>
        <div class="nav-links"><a href="books">Back to Books</a></div>
    </nav>

    <div class="container">
        <div class="card" style="max-width: 600px; margin: 0 auto;">
            <h2><%= isEdit ? "Edit Book" : "Add New Book" %></h2>
            
            <form action="books" method="post">
                <% if(isEdit) { %>
                    <input type="hidden" name="action" value="update">
                    <input type="hidden" name="id" value="<%= book.getId() %>">
                <% } else { %>
                    <input type="hidden" name="action" value="create">
                <% } %>

                <label>Title</label>
                <input type="text" name="title" value="<%= isEdit ? book.getTitle() : "" %>" required>

                <label>Author</label>
                <input type="text" name="author" value="<%= isEdit ? book.getAuthor() : "" %>" required>

                <label>ISBN</label>
                <input type="text" name="isbn" value="<%= isEdit ? book.getISBN() : "" %>" required>

                <label>Category</label>
                <input type="text" name="category" value="<%= isEdit ? book.getCategory() : "" %>" required>

                <label>Quantity</label>
                <input type="number" name="quantity" value="<%= isEdit ? book.getQuantity() : "" %>" required>

                <button type="submit" class="btn btn-primary">Save Book</button>
                <a href="books" class="btn" style="background:#ccc;">Cancel</a>
            </form>
        </div>
    </div>
</body>
</html>