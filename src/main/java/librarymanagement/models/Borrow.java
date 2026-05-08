package librarymanagement.models;

import java.time.LocalDateTime;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "borrow")

public class Borrow {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "copy_id", nullable = false)
	private BookCopy bookCopy;
	
	@ManyToOne
	@JoinColumn(name = "user_id", nullable = false)
	private User user;
	
	@Column(name = "borrow_date", nullable = false)
	private LocalDateTime borrowDate;
	
	@Column(name = "return_date")
	private LocalDateTime returnDate;
	
	@Column(name = "expected_return_date", insertable = false, updatable = false)
    private LocalDateTime expectedReturnDate;
	
	@OneToMany(mappedBy = "borrow")
	private Set<BorrowFee> borrowFees;
	
	@OneToMany(mappedBy = "borrow")
	private Set<PenaltyFee> penaltyFees;
	
	
	public Borrow() {
		
	}

	
	public Borrow(BookCopy bookCopy, User user, LocalDateTime borrowDate, LocalDateTime returnDate, LocalDateTime expectedReturnDate) {

		this.bookCopy = bookCopy;
		this.user = user;
		this.borrowDate = borrowDate;
		this.returnDate = returnDate;
		this.expectedReturnDate = expectedReturnDate;
	}
	
	// getters
	
	public Long getId(){
		return id;
	}	
	
	public BookCopy getBookCopy(){
		return bookCopy;
	}
	
	public User getUser(){
		return user;
	}
	
	public LocalDateTime getBorrowDate(){
		return borrowDate;
	}
	
	public LocalDateTime getReturnDate(){
		return returnDate;
	}
	
	public LocalDateTime getExpectedReturnDate() {
        return expectedReturnDate;
    }
	
	// setters
	
	public void setId(Long id){
		this.id = id;
	}
	
	public void setBookCopy(BookCopy bookCopy){
		this.bookCopy = bookCopy;
	}
	
	public void setUser(User user){
		this.user = user;
	}
	
	public void setBorrowDate(LocalDateTime borrowDate){
		this.borrowDate = borrowDate;
	}
	
	public void setReturnDate(LocalDateTime returnDate){
		this.returnDate = returnDate;
	}
	
	public void setExpectedReturnDate(LocalDateTime expectedReturnDate) {
		this.expectedReturnDate = expectedReturnDate;
	}
	

}