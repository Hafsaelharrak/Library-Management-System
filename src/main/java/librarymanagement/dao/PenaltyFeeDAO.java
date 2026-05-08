package librarymanagement.dao;

import java.util.List;

import librarymanagement.models.PenaltyFee;

public interface PenaltyFeeDAO {
	
	void create(PenaltyFee penaltyFees);
	
	PenaltyFee findById(Long id);
	
	List<PenaltyFee> findAll();
	
	void update(PenaltyFee penaltyFees);
	
	void delete(Long id);

}
