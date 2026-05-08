package librarymanagement.dao;

import java.util.List;

import librarymanagement.models.BorrowFee;

public interface BorrowFeeDAO {
	
	void create(BorrowFee borrowFees);
	
	BorrowFee findById(Long id);
	
	List<BorrowFee> findAll();
	
	void update(BorrowFee borrowFees);
	
	void delete(Long id);

}
