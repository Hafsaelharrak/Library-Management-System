package librarymanagement.services;

//import java.util.ArrayList;
import java.util.List;

import librarymanagement.dao.BookDAO;
import librarymanagement.models.Book;


public class BookService {
	
	private BookDAO bookDAO;
	
	public BookService(BookDAO bookDAO) {
		this.bookDAO = bookDAO;
	} 
	
	public void createBook(Book book) {
		bookDAO.create(book);
	}
	
	public Book getBookById(Long id) {
		return bookDAO.findById(id);
	}
	
	public List<Book> getAllBooks(){
		/*
		List<Book> books = new ArrayList<>();
		
		books.add(new Book("Clean Code", "Sakura Akari","9780132350884","Programming",5));
		books.add(new Book("Effective Java", "Yuuma Sasuke", "9780134685991","Programming",3));
		
		return books;
		*/
		
		
		return bookDAO.findAll() ;
	}
	
	public void updateBook(Book book) {
		bookDAO.update(book);
	}
	
	public void deleteBook(Long id) {
		 bookDAO.delete(id);
	}
}
                                                  