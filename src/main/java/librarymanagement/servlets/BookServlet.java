package librarymanagement.servlets;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import librarymanagement.dao.BookDAOImpl;
import librarymanagement.models.Book;
import librarymanagement.services.BookService;

@WebServlet("/books")
public class BookServlet extends HttpServlet {
    
    private BookService bookService;
    
    @Override
    public void init() throws ServletException{
        bookService = new BookService(new BookDAOImpl());
    }
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action = req.getParameter("action");
        String idParam = req.getParameter("id");
        
        if("new".equals(action)) {
            
            req.getRequestDispatcher("WEB-INF/views/book-form.jsp").forward(req, res);
        }
        else if("edit".equals(action) && idParam != null) {
            Long id = Long.parseLong(idParam);
            Book book = bookService.getBookById(id);
            req.setAttribute("book", book); 
            req.getRequestDispatcher("WEB-INF/views/book-form.jsp").forward(req, res);
        }
        else {
            
            List<Book> books = bookService.getAllBooks();
            req.setAttribute("books", books);
            req.getRequestDispatcher("WEB-INF/views/books.jsp").forward(req, res);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action = req.getParameter("action");
        
        if("create".equals(action)) {
            String title = req.getParameter("title");
            String author = req.getParameter("author");
            String isbn = req.getParameter("isbn");
            String category = req.getParameter("category");
            int quantity = Integer.parseInt(req.getParameter("quantity"));
            
            Book book = new Book(title, author, isbn, category, quantity);
            bookService.createBook(book);
        }
        else if("update".equals(action)) {
            Long id = Long.parseLong(req.getParameter("id"));
            Book book = bookService.getBookById(id);
            if(book != null) {
                book.setTitle(req.getParameter("title"));
                book.setAuthor(req.getParameter("author"));
                book.setISBN(req.getParameter("isbn"));
                book.setCategory(req.getParameter("category"));
                book.setQuantity(Integer.parseInt(req.getParameter("quantity")));
                bookService.updateBook(book);
            }
        }
        else if("delete".equals(action)) {
            Long id = Long.parseLong(req.getParameter("id"));
            bookService.deleteBook(id);
        }
        
        res.sendRedirect("books");
    }
}