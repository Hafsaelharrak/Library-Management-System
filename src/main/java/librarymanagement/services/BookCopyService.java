package librarymanagement.services;

import java.util.List;

import librarymanagement.dao.BookCopyDAO;
import librarymanagement.models.BookCopy;

public class BookCopyService {
	
	private BookCopyDAO bookCopyDAO;
	
	public BookCopyService(BookCopyDAO bookCopyDAO) {
		this.bookCopyDAO = bookCopyDAO;
	}
	
	public void createBookCopy(BookCopy bookCopy) {
		bookCopyDAO.create(bookCopy);
	}
	
	public BookCopy getBookCopyByID(Long id) {
		return bookCopyDAO.findById(id);
	}
	
	public List<BookCopy> getAllBookCopies(){
		return bookCopyDAO.findAll();
		/*List<BookCopy> copies = bookCopyDAO.findAll(); // calls DAO
	    System.out.println("DEBUG: Number of book copies = " + copies.size());
	    for (BookCopy copy : copies) {
	        System.out.println("DEBUG: BookCopy ID: " + copy.getId() + ", Book: " + (copy.getBook() != null ? copy.getBook().getTitle() : "null"));
	    }
	    return copies;*/
	}
	
	public void updateBookCopy(BookCopy bookCopy) {
		bookCopyDAO.update(bookCopy);
	}
	
	public void deleteBookCopy(Long id) {
		bookCopyDAO.delete(id);
	}

}
