package myApp4;

import java.util.List;

//Think of this as the contract.
//It does not say how these operations are implemented.
//It defines what operations are available for working with users, such as:
public interface IUserRepository {
	void addUser(User user);
	void updateUser(User user);
	void deleteUser(String userId);
	User getUserById(String userId);
	List<User> getAllUsers();
	List<User> searchUsers(String keyword);
	void save();
	
	
	

}
