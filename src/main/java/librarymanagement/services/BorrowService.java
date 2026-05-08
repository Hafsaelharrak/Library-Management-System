package librarymanagement.services;

import java.time.LocalDateTime;
import java.util.List;

import librarymanagement.dao.BorrowDAO;
import librarymanagement.models.Borrow;

public class BorrowService {
	
	private BorrowDAO borrowDAO;
	
	
	public BorrowService(BorrowDAO borrowDAO) {
	    this.borrowDAO = borrowDAO;
	}
	
	public void createBorrow(Borrow borrows) {
		borrowDAO.create(borrows);
	}
	
	public Borrow getBorrowById(Long id) {
		return borrowDAO.findById(id);
	}
	
	public List<Borrow> getAllBorrows(){
		return borrowDAO.findAll();
				
	}
	
	public void updateBorrow(Borrow borrows) {
		borrowDAO.update(borrows);
	}
	
	public void deleteBorrow(Long id) {
		borrowDAO.delete(id);
	}
	
	public void returnBook(Long borrowId) {
        Borrow borrow = borrowDAO.findById(borrowId);
        
        if (borrow != null && borrow.getReturnDate() == null) {
            borrow.setReturnDate(LocalDateTime.now());
            borrowDAO.update(borrow); // Trigger fires here
        }
    }

}
