package myApp4;

import java.util.List;

public interface IUserService {
	void addUser(User user);

	void updateUser(User user);

	void deleteUser(String userId);

	User getUserById(String userId);
	

	List<User> searchUsers(String keyword);

	List<User> getAllUsers();

}
