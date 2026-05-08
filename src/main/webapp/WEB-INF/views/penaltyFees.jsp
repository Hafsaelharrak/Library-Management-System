<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="librarymanagement.models.PenaltyFee" %>
<%@ page import="librarymanagement.models.User" %>
<%@ page import="librarymanagement.models.Borrow" %>
<%@ page import="java.time.format.DateTimeFormatter" %>

<%
    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Penalty Fees | Library System</title>
    <link rel="stylesheet" type="text/css" href="style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
</head>
<body>

<nav class="navbar">
    <h1><i class="fa-solid fa-feather-pointed"></i> The Archives</h1>
    <div class="nav-links">
        <a href="index.jsp">Dashboard</a>
        <a href="borrows">Borrows</a>
        <a href="penalty-fees">Penalty Fees</a>
    </div>
</nav>

<div class="container">

    <div class="card penalty-card">
        <h2><i class="fa-solid fa-scale-balanced" style="margin-right:10px; color:var(--danger);"></i> Manual Penalty Assessment</h2>
        <p style="color: var(--text-main); margin-bottom: 15px; font-size: 0.9em; font-style: italic;">
            Use this strictly for <b>Lost</b> or <b>Damaged</b> volumes.
            <br><i>(Late fees are calculated automatically upon return).</i>
        </p>

        <form action="penalty-fees" method="post" style="display: grid; grid-template-columns: 1fr 1fr 1fr 1fr auto; gap: 15px; align-items: end;">
            <input type="hidden" name="action" value="create">

            <div>
                <label>User</label>
                <select name="userId" required>
                    <% for(User u : (List<User>)request.getAttribute("users")) { %>
                    <option value="<%= u.getId() %>"><%= u.getFullname() %></option>
                    <% } %>
                </select>
            </div>

            <div>
                <label>Borrow Ref</label>
                <select name="borrowId" required>
                    <% for(Borrow b : (List<Borrow>)request.getAttribute("borrows")) { %>
                    <option value="<%= b.getId() %>">
                        <%= b.getBookCopy().getBook().getTitle() %>
                    </option>
                    <% } %>
                </select>
            </div>

            <div>
                <label>Fee Reason</label>
                <select name="feeType">
                    <option value="DAMAGED">Book Damaged</option>
                    <option value="LOST">Book Lost</option>
                </select>
            </div>

            <div>
                <label>Amount ($)</label>
                <input type="number" name="amount" step="0.01" placeholder="0.00" required>
            </div>

            <button type="submit" class="btn btn-danger" style="margin-bottom: 20px;margin-left:15px">Charge</button>
        </form>
    </div>

    <div class="card table-card">
        <div style="display:flex; justify-content:space-between; align-items:center;">
            <h2>Fee History</h2>
        </div>

        <table>
            <thead>
            <tr>
                <th>User</th>
                <th>Reason</th>
                <th>Amount</th>
                <th>Status</th>
                <th>Paid Date</th>
                <th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <%
                List<PenaltyFee> list = (List<PenaltyFee>) request.getAttribute("penaltyFees");
                if (list != null && !list.isEmpty()) {
                    for (PenaltyFee p : list) {
            %>
            <tr>
                <td>
                    <strong><%= p.getUser().getFullname() %></strong><br>
                    <small style="color:var(--text-light)"><%= p.getUser().getEmail() %></small>
                </td>

                <td>
                    <span class="badge badge-type"><%= p.getFeeType() %></span>
                    <br>
                    <small style="color:var(--text-light)"><%= p.getBorrow().getBookCopy().getBook().getTitle() %></small>
                </td>

                <td style="font-weight:bold; color: var(--primary);">
                    $<%= String.format("%.2f", p.getAmount()) %>
                </td>

                <td>
                    <% if(p.isPaid()) { %>
                    <span class="badge badge-paid">PAID</span>
                    <% } else { %>
                    <span class="badge badge-unpaid">UNPAID</span>
                    <% } %>
                </td>

                <td><%= (p.getPaidAt() != null) ? p.getPaidAt().format(fmt) : "-" %></td>

                <td>
                    <% if(!p.isPaid()) { %>
                    <form action="penalty-fees" method="post" style="display:inline">
                        <input type="hidden" name="action" value="pay">
                        <input type="hidden" name="id" value="<%= p.getId() %>">
                        <button type="submit" class="btn btn-primary btn-sm">Mark Paid</button>
                    </form>
                    <% } %>

                    <button onclick="deletePenalty(<%= p.getId() %>)" class="btn btn-danger btn-sm">Delete</button>
                </td>
            </tr>
            <%
                }
            } else {
            %>
            <tr>
                <td colspan="6" style="text-align:center; padding: 30px; color: var(--text-light); font-style: italic;">
                    No fees found. The archives are in perfect order.
                </td>
            </tr>
            <% } %>
            </tbody>
        </table>
    </div>
</div>

<script>
    function deletePenalty(id) {
        if(confirm("Are you sure you want to delete this penalty record?")) {
            fetch('penalty-fees?id=' + id, { method: 'DELETE' })
                .then(r => window.location.reload());
        }
    }
</script>

</body>
</html>