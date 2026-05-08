package librarymanagement.services;

import java.util.List;

import librarymanagement.dao.BorrowFeeDAO;
import librarymanagement.models.BorrowFee;

public class BorrowFeeService {
	
	private BorrowFeeDAO borrowFeeDAO;
	
	public BorrowFeeService(BorrowFeeDAO borrowFeeDAO) {
		this.borrowFeeDAO = borrowFeeDAO;
	}
	
	public void createBorrowFee(BorrowFee borrowFees) {
		borrowFeeDAO.create(borrowFees);
	}
	
	public BorrowFee getBorrowFeeBbyId(Long id) {
		return borrowFeeDAO.findById(id);
	}
	
	public List<BorrowFee> getAllBorrowFees(){
		return borrowFeeDAO.findAll();
	}
	
	public void updateBorrowFee(BorrowFee borrowFees) {
		borrowFeeDAO.update(borrowFees);
	}
	
	public void deleteBorrowFee(Long id) {
		borrowFeeDAO.delete(id);
	}
	
	public void markAsPaid(Long feeId) {
	    BorrowFee fee = borrowFeeDAO.findById(feeId);
	    if (fee != null && !fee.isPaid()) {
	        fee.setPaid(true);
	        fee.setPaidAt(java.time.LocalDateTime.now());
	        borrowFeeDAO.update(fee);
	    }
	}
	
}
