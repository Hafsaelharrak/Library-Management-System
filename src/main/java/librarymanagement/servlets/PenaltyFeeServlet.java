package librarymanagement.servlets;

import java.io.IOException;
import java.time.LocalDateTime;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import librarymanagement.dao.BorrowDAOImpl;
import librarymanagement.dao.PenaltyFeeDAOImpl;
import librarymanagement.dao.UserDAOImpl;
import librarymanagement.models.Borrow;
import librarymanagement.models.PenaltyFee;
import librarymanagement.models.User;
import librarymanagement.services.BorrowService;
import librarymanagement.services.PenaltyFeeService;
import librarymanagement.services.UserService;

@WebServlet("/penalty-fees")
public class PenaltyFeeServlet extends HttpServlet {

    private PenaltyFeeService penaltyFeeService;
    private UserService userService;
    private BorrowService borrowService;

    @Override
    public void init() {
        penaltyFeeService = new PenaltyFeeService(new PenaltyFeeDAOImpl());
        userService = new UserService(new UserDAOImpl());
        borrowService = new BorrowService(new BorrowDAOImpl());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        req.setAttribute("penaltyFees", penaltyFeeService.getAllPenalty());
        
        req.setAttribute("users", userService.getAllUsers());
        req.setAttribute("borrows", borrowService.getAllBorrows());
        
        req.getRequestDispatcher("/WEB-INF/views/penaltyFees.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        if ("pay".equals(action)) {
        	
            Long id = Long.parseLong(req.getParameter("id"));
            penaltyFeeService.markAsPaid(id);
            
        } else {

            try {

                Long userId = Long.parseLong(req.getParameter("userId"));
                Long borrowId = Long.parseLong(req.getParameter("borrowId"));
                User user = userService.getUserById(userId);
                Borrow borrow = borrowService.getBorrowById(borrowId);

                double amount = Double.parseDouble(req.getParameter("amount"));
                String typeStr = req.getParameter("feeType"); 
                PenaltyFee.FeeType feeType = PenaltyFee.FeeType.valueOf(typeStr);


                PenaltyFee pf = new PenaltyFee();
                pf.setUser(user);
                pf.setBorrow(borrow);
                pf.setAmount(amount);
                pf.setFeeType(feeType);
                pf.setPaid(false);
                pf.setCreatedAt(LocalDateTime.now());

                penaltyFeeService.createPenaltyFee(pf);
                
            } catch (Exception e) {
                e.printStackTrace(); 
            }
        }
        resp.sendRedirect("penalty-fees");
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = Long.parseLong(req.getParameter("id"));
        penaltyFeeService.deletePenaltyFee(id);
        resp.setStatus(HttpServletResponse.SC_OK);
    }
}