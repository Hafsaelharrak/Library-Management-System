package librarymanagement.models;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "penalty_fees")

public class PenaltyFee {
	
	public enum FeeType{
		LATE,
		LOST,
		DAMAGED
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "borrow_id", nullable = false)
	private Borrow borrow;
	
	@ManyToOne
	@JoinColumn(name = "user_id", nullable = false)
	private User user;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "fee_type", nullable = false)
	private FeeType feeType;
	
	@Column(name = "amount", nullable = false)
	private double amount;
	
	@Column(name = "paid", nullable = false)
	private boolean paid;
	
	@Column(name = "created_at", nullable = false)
	private LocalDateTime createdAt;
	
	@Column(name = "paid_at")
	private LocalDateTime paidAt;
	
	public PenaltyFee() {
		
	} 
	
	public PenaltyFee(Borrow borrow, User user, FeeType feeType, double amount,  boolean paid, LocalDateTime createdAt, LocalDateTime paidAt) {
		this.borrow = borrow;
		this.user = user;
		this.feeType = feeType;
		this.amount = amount;
		this.paid = paid;
		this.createdAt = createdAt;
		this.paidAt = paidAt;
	}
	
	// getters
	
	public Long getId(){
		return id;
	}	
	
	public Borrow getBorrow(){
		return borrow;
	}
	
	public User getUser(){
		return user;
	}
	
	public FeeType getFeeType() {
		return feeType;
	}
	
	public double getAmount() {
		return amount;
	}
	
	public boolean isPaid() {
		return paid;
	}
	
	public LocalDateTime getCreatedAt(){
		return createdAt;
	}
	
	public LocalDateTime getPaidAt(){
		return paidAt;
	}
	
	
	
	// setters
	
	public void setId(Long id){
		this.id = id;
	}
	
	public void setBorrow(Borrow borrow){
		this.borrow = borrow;
	}
	
	public void setUser(User user){
		this.user = user;
	}
	
	public void setFeeType(FeeType feeType) {
		this.feeType = feeType;
	}
	
	public void setAmount(double amount){
		this.amount = amount;
	}
	
	public void setPaid(boolean paid) {
		this.paid = paid;
	}
	
	public void setCreatedAt(LocalDateTime createdAt){
		this.createdAt = createdAt;
	}
	
	public void setPaidAt(LocalDateTime paidAt){
		this.paidAt = paidAt;
	}
}
