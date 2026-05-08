package librarymanagement.servlets;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import librarymanagement.dao.BorrowDAOImpl;
import librarymanagement.dao.BorrowFeeDAOImpl;
import librarymanagement.dao.UserDAOImpl;
import librarymanagement.models.Borrow;
import librarymanagement.models.BorrowFee;
import librarymanagement.models.User;
import librarymanagement.services.BorrowService;
import librarymanagement.services.BorrowFeeService;
import librarymanagement.services.UserService;

@WebServlet("/borrow-fees")
public class BorrowFeeServlet extends HttpServlet {

    private BorrowFeeService borrowFeeService;
    private UserService userService;
    private BorrowService borrowService;

    @Override
    public void init() {
        borrowFeeService = new BorrowFeeService(new BorrowFeeDAOImpl());
        userService = new UserService(new UserDAOImpl());
        borrowService = new BorrowService(new BorrowDAOImpl());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        List<BorrowFee> fees = borrowFeeService.getAllBorrowFees();
        req.setAttribute("borrowFees", fees);
        

        req.setAttribute("users", userService.getAllUsers());
        req.setAttribute("borrows", borrowService.getAllBorrows());
        
        req.getRequestDispatcher("/WEB-INF/views/borrowFees.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        if ("pay".equals(action)) {

            Long id = Long.parseLong(req.getParameter("id"));
            borrowFeeService.markAsPaid(id);
            
        } else {
       
            try {
                
                Long userId = Long.parseLong(req.getParameter("userId"));
                Long borrowId = Long.parseLong(req.getParameter("borrowId"));
                double amount = Double.parseDouble(req.getParameter("amount"));

                User user = userService.getUserById(userId);
                Borrow borrow = borrowService.getBorrowById(borrowId);

                BorrowFee fee = new BorrowFee();
                fee.setUserId(user);
                fee.setBorrow(borrow);
                fee.setAmount(amount);
                fee.setPaid(false); 
                fee.setCreatedAt(LocalDateTime.now());

                borrowFeeService.createBorrowFee(fee);
            } catch (Exception e) {
                
                e.printStackTrace();
            }
        }
        resp.sendRedirect("borrow-fees");
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = Long.parseLong(req.getParameter("id"));
        borrowFeeService.deleteBorrowFee(id);
        resp.setStatus(HttpServletResponse.SC_OK);
    }
}