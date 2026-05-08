package librarymanagement.services;

import java.util.List;

import librarymanagement.dao.PenaltyFeeDAO;
import librarymanagement.models.PenaltyFee;

public class PenaltyFeeService {
	
	private PenaltyFeeDAO penaltyFeeDAO;
	
	public PenaltyFeeService(PenaltyFeeDAO penaltyFeeDAO) {
		this.penaltyFeeDAO = penaltyFeeDAO;
	}
	
	public void createPenaltyFee(PenaltyFee penaltyFees) {
		penaltyFeeDAO.create(penaltyFees);
	}
	
	public PenaltyFee getPenaltyFeeById(Long id) {
		return penaltyFeeDAO.findById(id);
	}
	
	public List<PenaltyFee> getAllPenalty(){
		return penaltyFeeDAO.findAll();
		
	}
	
	public void updatePenaltyFee(PenaltyFee penaltyFees) {
		penaltyFeeDAO.update(penaltyFees);
	}
	
	public void deletePenaltyFee(Long id) {
		penaltyFeeDAO.delete(id);
	}
	
	public void markAsPaid(Long id) {
	    PenaltyFee penalty = penaltyFeeDAO.findById(id);
	    if (penalty != null && !penalty.isPaid()) {
	        penalty.setPaid(true);
	        penalty.setPaidAt(java.time.LocalDateTime.now());
	        penaltyFeeDAO.update(penalty);
	    }
	}

}
