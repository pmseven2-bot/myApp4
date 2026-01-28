package myApp4;

import java.util.List;

public class UserController {
	
	private final IUserService service;

	public UserController(IUserService service) {
		this.service = service;
	}
	public void addUser(User user) {
		service.addUser(user);
	}
	public List<User> getAllUsers() {
		return service.getAllUsers();
	}
	public void updateUser(User user) {
		service.updateUser(user);
	}
	public void deleteUser(String userId) {
		service.deleteUser(userId);
	}
	public User getUserById(String userId) {
		return service.getUserById(userId);
	}
	public List<User> searchUsers(String keyword) {
		return service.searchUsers(keyword);
	}
	
	//getAllUsers
}
