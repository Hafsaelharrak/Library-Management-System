package librarymanagement.servlets;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import librarymanagement.dao.*;
import librarymanagement.models.*;
import librarymanagement.services.*;

@WebServlet("/borrows")
public class BorrowServlet extends HttpServlet {

    private BorrowService borrowService;
    private UserService userService;
    private BookCopyService bookCopyService;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

    @Override
    public void init() throws ServletException {
        borrowService = new BorrowService(new BorrowDAOImpl());
        userService = new UserService(new UserDAOImpl());
        bookCopyService = new BookCopyService(new BookCopyDAOImpl());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action = req.getParameter("action");
        String idParam = req.getParameter("id");

        if ("new".equals(action)) {

            req.setAttribute("users", userService.getAllUsers());
            req.setAttribute("copies", bookCopyService.getAllBookCopies());
            req.getRequestDispatcher("WEB-INF/views/borrow-form.jsp").forward(req, res);
        } 
        else if ("edit".equals(action) && idParam != null) {
            Long id = Long.parseLong(idParam);
            Borrow borrow = borrowService.getBorrowById(id);
            req.setAttribute("borrow", borrow);
            req.setAttribute("users", userService.getAllUsers());
            req.setAttribute("copies", bookCopyService.getAllBookCopies());
            req.getRequestDispatcher("WEB-INF/views/borrow-form.jsp").forward(req, res);
        } 
        else {
            List<Borrow> borrows = borrowService.getAllBorrows();
            req.setAttribute("borrows", borrows);
            req.getRequestDispatcher("WEB-INF/views/borrows.jsp").forward(req, res);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action = req.getParameter("action");

        try {
            if ("create".equals(action)) {
                handleCreate(req, res);
            } else if ("update".equals(action)) {
                handleUpdate(req, res);
            } else if ("delete".equals(action)) {
                Long id = Long.parseLong(req.getParameter("id"));
                borrowService.deleteBorrow(id);
                res.sendRedirect("borrows");
            }
        } catch (Exception e) {
            e.printStackTrace();
            res.sendError(HttpServletResponse.SC_BAD_REQUEST, "Error processing request");
        }
    }

    private void handleCreate(HttpServletRequest req, HttpServletResponse res) throws IOException {
        Long userId = Long.parseLong(req.getParameter("userId"));
        Long copyId = Long.parseLong(req.getParameter("copyId"));

        User user = userService.getUserById(userId);
        BookCopy copy = bookCopyService.getBookCopyByID(copyId);
        LocalDateTime borrowDate = parseDate(req.getParameter("borrowDate"), LocalDateTime.now());
        LocalDateTime expectedDate = borrowDate.plusDays(14);

        Borrow borrow = new Borrow();
        borrow.setUser(user);
        borrow.setBookCopy(copy);
        borrow.setBorrowDate(borrowDate);
        borrow.setExpectedReturnDate(expectedDate);
        borrow.setReturnDate(null); 

        borrowService.createBorrow(borrow);
        
        // Update copy status
        copy.setStatus(BookCopy.Status.BORROWED);
        bookCopyService.updateBookCopy(copy);
        
        res.sendRedirect("borrows");
    }

    private void handleUpdate(HttpServletRequest req, HttpServletResponse res) throws IOException {
        Long id = Long.parseLong(req.getParameter("id"));
        Borrow borrow = borrowService.getBorrowById(id);

        if (borrow == null) {
            res.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        Long userId = Long.parseLong(req.getParameter("userId"));
        Long copyId = Long.parseLong(req.getParameter("copyId"));
        User user = userService.getUserById(userId);
        BookCopy copy = bookCopyService.getBookCopyByID(copyId);

        LocalDateTime borrowDate = parseDate(req.getParameter("borrowDate"), borrow.getBorrowDate());
        LocalDateTime actualReturnDate = parseDate(req.getParameter("returnDate"), null);

        borrow.setUser(user);
        borrow.setBookCopy(copy);
        borrow.setBorrowDate(borrowDate);
        borrow.setReturnDate(actualReturnDate);

        borrowService.updateBorrow(borrow);
        
        // If returned, free up the book copy
        if(actualReturnDate != null) {
            copy.setStatus(BookCopy.Status.AVAILABLE);
            bookCopyService.updateBookCopy(copy);
        }

        res.sendRedirect("borrows");
    }

    private LocalDateTime parseDate(String dateStr, LocalDateTime defaultValue) {
        if (dateStr == null || dateStr.isEmpty()) return defaultValue;
        try {
            return LocalDateTime.parse(dateStr, FORMATTER);
        } catch (DateTimeParseException e) {
            return defaultValue;
        }
    }
}