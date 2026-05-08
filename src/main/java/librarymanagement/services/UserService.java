package librarymanagement.services;

import java.util.List;

import librarymanagement.dao.UserDAO;
import librarymanagement.models.User;

public class UserService {
	
	private UserDAO userDAO;
	
	public UserService(UserDAO userDAO) {
		this.userDAO = userDAO;
	}
	
	public void createUser(User user) {
		userDAO.create(user);
	}
	
	public User getUserById(Long id) {
		return userDAO.findById(id);
	}
	
	public List<User> getAllUsers(){
		return userDAO.findAll();
	}
	
	public void updateUser(User user) {
		userDAO.update(user);
	}
	
	public void deleteUser(Long id) {
		userDAO.delete(id);
	}
	

}
