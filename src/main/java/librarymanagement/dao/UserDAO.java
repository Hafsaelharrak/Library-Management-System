package librarymanagement.dao;

import java.util.List;

import librarymanagement.models.User;

public interface UserDAO {
	
	void create(User user);
	
	User findById(Long id);
	
	List<User> findAll();
	
	void update(User user);
	
	void delete(Long id);

}
