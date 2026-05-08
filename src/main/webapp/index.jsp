<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Dashboard | The Archives</title>
    <link rel="stylesheet" type="text/css" href="style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
</head>
<body>

<nav class="navbar">
    <h1><i class="fa-solid fa-feather-pointed"></i> The Archives</h1>
    <div class="nav-links">
        <span>Welcome, Librarian</span>
    </div>
</nav>

<div class="container">

    <div class="header-section">
        <h2>Management Dashboard</h2>
        <p>Select a volume to manage library resources.</p>
    </div>

    <div class="grid">

        <a href="users" class="card">
            <i class="fa-solid fa-users gold-icon"></i>
            <h3>Users</h3>
            <p>Manage members, admins, and borrowers.</p>
            <span class="btn btn-primary">Manage Users &rarr;</span>
        </a>

        <a href="books" class="card">
            <i class="fa-solid fa-book-journal-whills gold-icon"></i>
            <h3>Books Catalog</h3>
            <p>Add, edit, or delete book titles and ISBNs.</p>
            <span class="btn btn-primary">Manage Catalog &rarr;</span>
        </a>

        <a href="book-copies" class="card">
            <i class="fa-solid fa-layer-group gold-icon"></i>
            <h3>Physical Copies</h3>
            <p>Track individual book copies and their conditions.</p>
            <span class="btn btn-primary">View Inventory &rarr;</span>
        </a>

        <a href="borrows" class="card">
            <i class="fa-solid fa-hourglass-half gold-icon"></i>
            <h3>Borrows</h3>
            <p>Issue books, handle returns, and track due dates.</p>
            <span class="btn btn-primary">Go to Borrows &rarr;</span>
        </a>

        <a href="penalty-fees" class="card penalty-card">
            <i class="fa-solid fa-scale-balanced gold-icon" style="color: var(--danger);"></i>
            <h3>Penalty Fees</h3>
            <p>View outstanding fines and process payments.</p>
            <span class="btn btn-primary btn-danger">Manage Fees &rarr;</span>
        </a>

    </div>
</div>

</body>
</html>