package librarymanagement.dao;

import java.util.List;

import librarymanagement.models.Book;

public interface BookDAO {
	
	void create(Book book);
	
	Book findById(Long id);
	
	List<Book> findAll();
	
	void update(Book book);
	
	void delete(Long id);
}
