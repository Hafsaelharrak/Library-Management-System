package librarymanagement.models;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "book_copies")

public class BookCopy {
	
	public enum Status{
		AVAILABLE,
		BORROWED,
		LOST,
		DAMAGED
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "book_id", nullable = false)
	private Book book;
	
	@Column(name="copy_number",nullable = false)
	private int copyNumber;
	
	@Enumerated(EnumType.STRING)
	@Column(name="status", nullable=false)
	private Status status;
	
	@Column(name="is_active",nullable = false)
	private boolean active;
	
	@OneToMany(mappedBy = "bookCopy")
	private Set<Borrow> borrows;
	
	public BookCopy() {
		
	}

	
	public BookCopy(Book book, int copyNumber, Status status, boolean active) {
		this.book = book;
		this.copyNumber = copyNumber;
		this.status = status;
		this.active = active;
	}
	
	// getters
	
	public Long getId(){
		return id;
	}	
	
	public Book getBook(){
		return book;
	}
	
	public int getCopyNumber(){
		return copyNumber;
	}
	
	public Status getStatus(){
		return status;
	}
	
	public boolean isActive(){
		return active;
	}
	
	
	
	// setters
	
	public void setId(Long id){
		this.id = id;
	}
	
	public void setBook(Book book){
		this.book = book;
	}
	
	public void setCopyNumber(int copyNumber){
		this.copyNumber = copyNumber;
	}
	
	public void setStatus(Status status){
		this.status = status;
	}
	
	public void setActive(boolean active){
		this.active = active;
	}
	
	

}
