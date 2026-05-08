package librarymanagement.models;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")

public class User {
	
	public enum UserRole{
		ADMIN,
		BORROWER
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "fullname" ,nullable = false)
	private String fullname;
	
	@Column(name="email", nullable = false, unique = true)
	private String email;
	
	@Column(name="password_hash", nullable = false)
	private String password;
	
	@Enumerated(EnumType.STRING)
	@Column(name="user_role", nullable = false)
	private UserRole userRole;
	
	@OneToMany(mappedBy = "user")
	private Set<Borrow> borrows;
	
	@OneToMany(mappedBy = "user")
	private Set<BorrowFee> borrowFees;
	
	@OneToMany(mappedBy = "user")
	private Set<PenaltyFee> penaltyFees;
	
	public User() {
		
	}

	
	public User(String fullname, String email, String password, UserRole userRole) {
		this.fullname = fullname;
		this.email = email;
		this.password = password;
		this.userRole = userRole;
	}
	
	// getters
	
	public Long getId(){
		return id;
	}	
	
	public String getFullname(){
		return fullname;
	}
	
	public String getEmail(){
		return email;
	}
	
	public String getPassword(){
		return password;
	}
	
	public UserRole getUserRole(){
		return userRole;
	}
	
	
	
	// setters
	
	public void setId(Long id){
		this.id = id;
	}
	
	public void setFullname(String fullname){
		this.fullname = fullname;
	}
	
	public void setEmail(String email){
		this.email = email;
	}
	
	public void setPassword(String password){
		this.password = password;
	}
	
	public void setUserRole(UserRole userRole){
		this.userRole = userRole;
	}
	

}
