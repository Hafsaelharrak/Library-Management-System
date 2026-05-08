<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="librarymanagement.models.BorrowFee" %>
<%@ page import="librarymanagement.models.User" %>
<%@ page import="librarymanagement.models.Borrow" %>
<%@ page import="java.time.format.DateTimeFormatter" %>

<%
    
    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Borrow Fees | The Archives</title>
    <link rel="stylesheet" type="text/css" href="style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
</head>
<body>

    <nav class="navbar">
        <h1><i class="fa-solid fa-feather-pointed"></i> The Archives</h1>
        <div class="nav-links">
            <a href="index.jsp">Dashboard</a>
            <a href="borrows">Borrows</a>
            <a href="penalty-fees">Penalties</a>
            </div>
    </nav>

    <div class="container">
        <div class="card table-card">
            <div style="display:flex; justify-content:space-between; align-items:center;">
                <h2>Rental Fee History</h2>
            </div>
            
            <table>
                <thead>
                    <tr>
                        <th>Patron</th>
                        <th>Book Reference</th>
                        <th>Amount</th>
                        <th>Status</th>
                        <th>Paid Date</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                    List<BorrowFee> fees = (List<BorrowFee>) request.getAttribute("borrowFees");
                    if (fees != null && !fees.isEmpty()) {
                        for (BorrowFee fee : fees) {
                    %>
                    <tr>
                        <td>
                            <strong><%= fee.getUserId().getFullname() %></strong>
                        </td>
                        
                        <td>
                            <%= fee.getBorrow().getBookCopy().getBook().getTitle() %>
                            <br>
                            <small style="color: #888;">Loan Date: <%= fee.getBorrow().getBorrowDate().format(fmt) %></small>
                        </td>
                        
                        <td style="font-weight:bold; color: var(--primary);">
                            $<%= String.format("%.2f", fee.getAmount()) %>
                        </td>
                        
                        <td>
                            <% if(fee.isPaid()) { %>
                                <span class="badge badge-paid" style="background-color: var(--success);">PAID</span>
                            <% } else { %>
                                <span class="badge badge-unpaid" style="background-color: var(--danger);">UNPAID</span>
                            <% } %>
                        </td>

                        <td>
                            <%= (fee.getPaidAt() != null) ? fee.getPaidAt().format(fmt) : "-" %>
                        </td>

                        <td>
                            <% if(!fee.isPaid()) { %>
                                <form action="borrow-fees" method="post" style="display:inline">
                                    <input type="hidden" name="action" value="pay">
                                    <input type="hidden" name="id" value="<%= fee.getId() %>">
                                    <button type="submit" class="btn btn-primary btn-sm">Mark Paid</button>
                                </form>
                            <% } %>
                            
                            <button onclick="deleteFee(<%= fee.getId() %>)" class="btn btn-danger btn-sm">Delete</button>
                        </td>
                    </tr>
                    <% 
                        }
                    } else {
                    %>
                    <tr>
                        <td colspan="6" style="text-align:center; padding: 40px; color: var(--text-light);">
                            No rental fees recorded.
                        </td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    </div>

    <script>
        function deleteFee(id) {
            if(confirm("Are you sure you want to delete this fee record permanently?")) {
                fetch('borrow-fees?id=' + id, { method: 'DELETE' })
                .then(r => window.location.reload());
            }
        }
    </script>

</body>
</html>