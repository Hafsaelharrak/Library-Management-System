package librarymanagement.dao;

import java.util.List;

import librarymanagement.models.Borrow;

public interface BorrowDAO {
	
	void create(Borrow borrows);
	
	Borrow findById(Long id);
	
	List<Borrow> findAll();
	
	void update(Borrow borrows);
	
	void delete(Long id);

}
