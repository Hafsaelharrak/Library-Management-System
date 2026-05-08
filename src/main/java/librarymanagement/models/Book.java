package librarymanagement.models;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "books")

public class Book {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private String title;
	
	@Column(nullable = false)
	private String author;
	
	@Column(nullable = false)
	private String ISBN;
	
	private String category;
	
	@Column(nullable = false)
	private int quantity;
	
	@OneToMany(mappedBy = "book")
	private Set<BookCopy> copies;
	
	
	public Book() {
		
	}
	
	public Book(String title, String author, String ISBN, String category, int quantity) {
		this.title = title;
		this.author = author;
		this.ISBN = ISBN;
		this.category = category;
		this.quantity = quantity;
	}
	
	// getters
	
	public Long getId(){
		return id;
	}	
	
	public String getTitle(){
		return title;
	}
	
	public String getAuthor(){
		return author;
	}
	
	public String getISBN(){
		return ISBN;
	}
	
	public String getCategory(){
		return category;
	}
	
	public int getQuantity(){
		return quantity;
	}
	
	// setters
	
	public void setId(Long id){
		this.id = id;
	}
	
	public void setTitle(String title){
		this.title = title;
	}
	
	public void setAuthor(String author){
		this.author = author;
	}
	
	public void setISBN(String ISBN){
		this.ISBN = ISBN;
	}
	
	public void setCategory(String category){
		this.category = category;
	}
	
	public void setQuantity(int quantity){
		this.quantity = quantity;
	}
	
	
	
}
