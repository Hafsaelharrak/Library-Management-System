<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="librarymanagement.models.Borrow" %>
<%@ page import="java.time.format.DateTimeFormatter" %>

<% 

    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MMM dd, yyyy"); 
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Circulation Desk | The Archives</title>
    <link rel="stylesheet" type="text/css" href="style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
</head>
<body>

    <nav class="navbar">
        <h1><i class="fa-solid fa-feather-pointed"></i> The Archives</h1>
        <div class="nav-links">
            <a href="index.jsp">Dashboard</a>
            <a href="borrows">Borrows</a>
            <a href="borrow-fees">Borrow Fees</a>
            <a href="penalty-fees">Penalty Fees</a>
        </div>
    </nav>

    <div class="container">
        
        <div class="header-section" style="display:flex; justify-content:space-between; align-items:center; margin-bottom: 20px;">
            <div>
                <h2>Borrows Desk</h2>
                <p>Manage book loans and returns.</p>
            </div>
            <a href="borrows?action=new" class="btn btn-primary" style="font-size: 0.9rem;">+ Issue New Book</a>
        </div>

        <div class="card table-card" style="padding: 0;">
            <table>
                <thead>
                    <tr>
                        <th>Patron</th>
                        <th>Volume Title</th>
                        <th>Date Issued</th>
                        <th>Status</th>
                        <th>Librarian Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                    List<Borrow> borrows = (List<Borrow>) request.getAttribute("borrows");
                    if (borrows != null && !borrows.isEmpty()) {
                        for(Borrow b : borrows) {
                    %>
                    <tr>
                        <td style="font-weight: bold; color: var(--primary);">
                            <%= b.getUser().getFullname() %>
                        </td>
                        
                        <td>
                            <%= b.getBookCopy().getBook().getTitle() %> 
                            <span style="color: #888; font-size: 0.8em;">(Copy #<%= b.getBookCopy().getCopyNumber() %>)</span>
                        </td>
                        
                        <td>
                            <%= (b.getBorrowDate() != null) ? b.getBorrowDate().format(fmt) : "-" %>
                        </td>
                        
                        <td>
                            <% if(b.getReturnDate() == null) { %>
                                <span class="badge badge-unpaid" style="background-color: var(--primary); color: white;">ACTIVE LOAN</span>
                            <% } else { %>
                                <span class="badge badge-paid" style="background-color: var(--success);">RETURNED</span>
                                <div style="font-size: 0.7em; color: #666; margin-top: 4px;">
                                    <%= b.getReturnDate().format(fmt) %>
                                </div>
                            <% } %>
                        </td>
                        
                        <td>
                            <a href="borrows?action=edit&id=<%= b.getId() %>" class="btn btn-sm btn-primary" style="margin-right: 5px;">
                                Manage
                            </a>
                            
                            <form action="borrows" method="post" style="display:inline;" onsubmit="return confirm('Are you sure you want to delete this record from the archives?');">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="id" value="<%= b.getId() %>">
                                <button type="submit" class="btn btn-sm btn-danger" style="border:none; color: var(--danger);">
                                    Delete
                                </button>
                            </form>
                        </td>
                    </tr>
                    <% 
                        } 
                    } else { 
                    %>
                    <tr>
                        <td colspan="5" style="text-align:center; padding: 40px; color: var(--text-light);">
                            The circulation log is currently empty.
                        </td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    </div>

</body>
</html>