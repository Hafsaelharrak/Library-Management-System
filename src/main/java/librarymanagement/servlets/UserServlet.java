package librarymanagement.servlets;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import librarymanagement.dao.UserDAOImpl;
import librarymanagement.models.User;
import librarymanagement.services.UserService;

@WebServlet("/users")
public class UserServlet extends HttpServlet {

    private UserService userService;

    @Override
    public void init() throws ServletException {
        userService = new UserService(new UserDAOImpl());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action = req.getParameter("action");
        String idParam = req.getParameter("id");

        if ("new".equals(action)) {
            req.getRequestDispatcher("WEB-INF/views/user-form.jsp").forward(req, res);
        }
        else if ("edit".equals(action) && idParam != null) {
            Long id = Long.parseLong(idParam);
            User user = userService.getUserById(id);
            req.setAttribute("user", user);
            req.getRequestDispatcher("WEB-INF/views/user-form.jsp").forward(req, res);
        }
        else {
            List<User> users = userService.getAllUsers();
            req.setAttribute("users", users);
            req.getRequestDispatcher("WEB-INF/views/users.jsp").forward(req, res);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action = req.getParameter("action");

        if ("create".equals(action)) {
            String fullname = req.getParameter("fullname");
            String email = req.getParameter("email");
            String password = req.getParameter("password");
            User.UserRole role = User.UserRole.valueOf(req.getParameter("userRole"));
            User user = new User(fullname, email, password, role);
            userService.createUser(user);
        }
        else if ("update".equals(action)) {
            Long id = Long.parseLong(req.getParameter("id"));
            User user = userService.getUserById(id);
            if (user != null) {
                user.setFullname(req.getParameter("fullname"));
                user.setEmail(req.getParameter("email"));
                user.setPassword(req.getParameter("password"));
                user.setUserRole(User.UserRole.valueOf(req.getParameter("userRole")));
                userService.updateUser(user);
            }
        }
        else if ("delete".equals(action)) {
            Long id = Long.parseLong(req.getParameter("id"));
            userService.deleteUser(id);
        }
        
        res.sendRedirect("users");
    }
}