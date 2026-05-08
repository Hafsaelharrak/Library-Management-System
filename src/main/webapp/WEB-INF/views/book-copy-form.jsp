<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="librarymanagement.models.Book" %>
<%@ page import="librarymanagement.models.BookCopy" %>
<%@ page import="librarymanagement.models.BookCopy.Status" %>
<% 
    BookCopy copy = (BookCopy) request.getAttribute("bookCopy");
    List<Book> books = (List<Book>) request.getAttribute("books");
    boolean isEdit = (copy != null);
%>
<!DOCTYPE html>
<html>
<head>
    <title><%= isEdit ? "Edit Copy" : "New Copy" %></title>
    <link rel="stylesheet" type="text/css" href="style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
</head>
<body>
    <nav class="navbar">
        <h1><i class="fa-solid fa-feather-pointed"></i> The Archives</h1>
        <div class="nav-links"><a href="book-copies">Back to Copies</a></div>
    </nav>

    <div class="container">
        <div class="card" style="max-width: 600px; margin: 0 auto;">
            <h2><%= isEdit ? "Edit Book Copy" : "Add Physical Copy" %></h2>
            
            <form action="book-copies" method="post">
                <% if(isEdit) { %>
                    <input type="hidden" name="action" value="update">
                    <input type="hidden" name="id" value="<%= copy.getId() %>">
                <% } else { %>
                    <input type="hidden" name="action" value="create">
                <% } %>

                <label>Select Book</label>
                <select name="bookId" required>
                    <% for(Book b : books) { 
                        boolean selected = isEdit && b.getId().equals(copy.getBook().getId());
                    %>
                        <option value="<%= b.getId() %>" <%= selected ? "selected" : "" %>>
                            <%= b.getTitle() %> (ISBN: <%= b.getISBN() %>)
                        </option>
                    <% } %>
                </select>

                <label>Copy Number (Inventory ID)</label>
                <input type="number" name="copyNumber" value="<%= isEdit ? copy.getCopyNumber() : "" %>" placeholder="e.g. 1, 2, 3..." required>

                <label>Status</label>
                <select name="status">
                    <% for(Status s : Status.values()) { 
                        boolean selected = isEdit && s.equals(copy.getStatus());
                    %>
                        <option value="<%= s %>" <%= selected ? "selected" : "" %>><%= s %></option>
                    <% } %>
                </select>

                <button type="submit" class="btn btn-primary">Save Copy</button>
            </form>
        </div>
    </div>
</body>
</html>