package librarymanagement.dao;

import java.util.List;

import librarymanagement.models.BookCopy;

public interface BookCopyDAO {
	
	void create(BookCopy bookCopy);
	
	BookCopy findById(Long id);
	
	List<BookCopy> findAll();
	
	void update(BookCopy bookCopy);
	
	void delete(Long id);

}
