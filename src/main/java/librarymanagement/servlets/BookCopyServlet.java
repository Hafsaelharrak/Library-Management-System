package librarymanagement.servlets;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import librarymanagement.dao.BookCopyDAOImpl;
import librarymanagement.dao.BookDAOImpl;
import librarymanagement.models.Book;
import librarymanagement.models.BookCopy;
import librarymanagement.models.BookCopy.Status;
import librarymanagement.services.BookCopyService;
import librarymanagement.services.BookService;

@WebServlet("/book-copies")
public class BookCopyServlet extends HttpServlet {
    
    private BookCopyService bookCopyService;
    private BookService bookService;
    
    @Override
    public void init() throws ServletException{
        bookCopyService = new BookCopyService(new BookCopyDAOImpl());
        bookService = new BookService(new BookDAOImpl());
    }
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
        String action = req.getParameter("action");
        String idParam = req.getParameter("id");
        
        if("new".equals(action)) {
            
            List<Book> books = bookService.getAllBooks();
            req.setAttribute("books", books);
            req.getRequestDispatcher("WEB-INF/views/book-copy-form.jsp").forward(req, res);
        }
        else if("edit".equals(action) && idParam != null) {
            Long id = Long.parseLong(idParam);
            BookCopy bookCopy = bookCopyService.getBookCopyByID(id);
            List<Book> books = bookService.getAllBooks();
            
            req.setAttribute("bookCopy", bookCopy);
            req.setAttribute("books", books);
            req.getRequestDispatcher("WEB-INF/views/book-copy-form.jsp").forward(req, res);
        }
        else {
            
            List<BookCopy> copies = bookCopyService.getAllBookCopies();
            req.setAttribute("copies", copies);
            req.getRequestDispatcher("WEB-INF/views/book-copies.jsp").forward(req, res);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
        String action = req.getParameter("action");
        
        if("create".equals(action)) {
            Long bookId = Long.parseLong(req.getParameter("bookId"));
            String statusParam = req.getParameter("status");
            Integer copyNumber = Integer.parseInt(req.getParameter("copyNumber"));
            
            Book book = bookService.getBookById(bookId);
            BookCopy bookCopy = new BookCopy();
            bookCopy.setBook(book);
            bookCopy.setCopyNumber(copyNumber);
            bookCopy.setStatus(Status.valueOf(statusParam.toUpperCase()));
            bookCopy.setActive(true);
            
            bookCopyService.createBookCopy(bookCopy);
        }
        else if ("update".equals(action)) {
            Long id = Long.parseLong(req.getParameter("id"));
            Long bookId = Long.parseLong(req.getParameter("bookId"));
            String statusParam = req.getParameter("status");
            Integer copyNumber = Integer.parseInt(req.getParameter("copyNumber"));
            
            BookCopy bookCopy = bookCopyService.getBookCopyByID(id);
            Book book = bookService.getBookById(bookId);
            
            if(bookCopy != null && book != null) {
                bookCopy.setBook(book);
                bookCopy.setCopyNumber(copyNumber);
                bookCopy.setStatus(Status.valueOf(statusParam.toUpperCase()));
                
                bookCopyService.updateBookCopy(bookCopy);
            }
        }
        else if("delete".equals(action)) {
            Long id = Long.parseLong(req.getParameter("id"));
            bookCopyService.deleteBookCopy(id);
        }
        

        res.sendRedirect("book-copies");
    }
}