<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="librarymanagement.models.User" %>
<%@ page import="librarymanagement.models.BookCopy" %>
<%@ page import="librarymanagement.models.Borrow" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<% 
    Borrow borrow = (Borrow) request.getAttribute("borrow");
    List<User> users = (List<User>) request.getAttribute("users");
    List<BookCopy> copies = (List<BookCopy>) request.getAttribute("copies");
    boolean isEdit = (borrow != null);
    DateTimeFormatter isoFmt = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
%>
<!DOCTYPE html>
<html>
<head>
    <title><%= isEdit ? "Update Borrow" : "New Borrow" %></title>
    <link rel="stylesheet" type="text/css" href="style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
</head>
<body>
    <nav class="navbar">
        <h1><i class="fa-solid fa-feather-pointed"></i> The Archives</h1>
        <div class="nav-links"><a href="borrows">Back to Borrows</a></div>
    </nav>

    <div class="container">
        <div class="card" style="max-width: 600px; margin: 0 auto;">
            <h2><%= isEdit ? "Update / Return Book" : "Create New Borrow" %></h2>
            
            <form action="borrows" method="post">
                <% if(isEdit) { %>
                    <input type="hidden" name="action" value="update">
                    <input type="hidden" name="id" value="<%= borrow.getId() %>">
                <% } else { %>
                    <input type="hidden" name="action" value="create">
                <% } %>

                <label>User</label>
                <select name="userId">
                    <% for(User u : users) { 
                        boolean selected = isEdit && u.getId().equals(borrow.getUser().getId());
                    %>
                        <option value="<%= u.getId() %>" <%= selected ? "selected" : "" %>><%= u.getFullname() %></option>
                    <% } %>
                </select>

                <label>Book Copy</label>
                <select name="copyId">
                    <% for(BookCopy c : copies) { 
                        // Only show Available copies OR the one currently borrowed by this user
                         boolean selected = isEdit && c.getId().equals(borrow.getBookCopy().getId());
                    %>
                        <option value="<%= c.getId() %>" <%= selected ? "selected" : "" %>>
                            <%= c.getBook().getTitle() %> (#<%= c.getCopyNumber() %>) - <%= c.getStatus() %>
                        </option>
                    <% } %>
                </select>

                <label>Borrow Date</label>
                <input type="datetime-local" name="borrowDate" 
                       value="<%= (isEdit && borrow.getBorrowDate() != null) ? borrow.getBorrowDate().format(isoFmt) : "" %>" required>

                <% if(isEdit) { %>
                    <label style="color:var(--primary); margin-top:15px;">Return Date (Set this to return book)</label>
                    <input type="datetime-local" name="returnDate" 
                           value="<%= (borrow.getReturnDate() != null) ? borrow.getReturnDate().format(isoFmt) : "" %>">
                <% } %>

                <button type="submit" class="btn btn-primary"><%= isEdit ? "Update Record" : "Issue Book" %></button>
            </form>
        </div>
    </div>
</body>
</html>