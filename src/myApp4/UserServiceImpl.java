//package myApp4;
//
//import java.io.File;
//import java.util.ArrayList;
//import java.util.List;
//
//import javax.xml.transform.OutputKeys;
//import javax.xml.transform.Transformer;
//import javax.xml.transform.TransformerFactory;
//import javax.xml.transform.dom.DOMSource;
//import javax.xml.transform.stream.StreamResult;
//
//import org.w3c.dom.Document;
//import org.w3c.dom.Element;
//import org.w3c.dom.NodeList;
//
//
//public class UserServiceImpl implements IUserService {
//
//	private final IUserRepository repo;
//	//private Document document;
//	//private  String filePath = "Userxml";
//
//
//	public UserServiceImpl(IUserRepository repo) {
//		this.repo = repo;
//		//this.filePath = filePath;
//	}
//
//	@Override
//	// Notice the lowercase user — that’s the actual object passed into the method.
//	public void addUser(User user) {
//		// User.getId() → calls a method on the class (static)
//		// user.getId() → calls a method on the object (instance)
//
//		Element root = document.getDocumentElement();
//
//		Element userEl = document.createElement("user");
//		userEl.setAttribute("id", user.getId());
//		// id, String firstName, String lastName, String city, String phone, String
//		// ageGroup, String status) {
//		createElement("Id", user.getId(), userEl);
//		createElement("firstname", user.getFirstName(), userEl);
//		createElement("lastname", user.getLastName(), userEl);
//		createElement("city", user.getCity(), userEl);
//		createElement("phone", user.getPhone(), userEl);
//		createElement("ageGroup", user.getAgeGroup(), userEl);
//		createElement("status", user.getStatus(), userEl);
//
//		root.appendChild(userEl);
//		save();
//
//		if (repo.getUserById(user.getId()) != null) {
//			throw new IllegalArgumentException("User ID already exists.");
//		}
//
//	}
//
//	private void save() {
//		try {
//			Transformer transformer = TransformerFactory.newInstance().newTransformer();
//			transformer.setOutputProperty(OutputKeys.INDENT, "yes");
//
//			DOMSource source = new DOMSource(document);
//			StreamResult result = new StreamResult(new File(filePath));
//
//			transformer.transform(source, result);
//
//		} catch (Exception e) {
//			throw new RuntimeException("Failed to save XML", e);
//		}
//	}
//
//	private void createElement(String tag, String value, Element parent) {
//		Element el = document.createElement(tag);
//		el.appendChild(document.createTextNode(value));
//		parent.appendChild(el);
//
//	}
//
//	@Override
//	public void updateUser(User user) {
//		validateUser(user);
//
//		if (repo.getUserById(user.getId()) == null) {
//			throw new IllegalArgumentException("User not found: " + user.getId());
//		}
//		repo.updateUser(user);
//	}
//
//	private void validateUser(User user) {
//		// TODO Auto-generated method stub
//
//	}
//
//	@Override
//	public void deleteUser(String userId) {
//		NodeList list = document.getElementsByTagName("user");
//
//		for (int i = 0; i < list.getLength(); i++) {
//			Element el = (Element) list.item(i);
//			if (el.getAttribute("id").equals(userId)) {
//				el.getParentNode().removeChild(el);
//				break;
//			}
//		}
//
//	}
//
//	@Override
//	public User getUserById(String userId) {
//		NodeList list = document.getElementsByTagName("user");
//
//		for (int i = 0; i < list.getLength(); i++) {
//			Element el = (Element) list.item(i);
//			if (el.getAttribute("id").equals(userId)) {
//				return parseUser(el);
//			}
//		}
//		return null;
//	}
//
//	private User parseUser(Element el) {
//		// TODO Auto-generated method stub
//		return null;
//	}
//
//	@Override
//	public List<User> searchUsers(String keyword) {
//		keyword = keyword.toLowerCase();
//		List<User> results = new ArrayList<>();
//
//		for (User u : getAllUsers()) {
//			if (u.getId().toLowerCase().contains(keyword) ||
//
//					u.getFirstName().toLowerCase().contains(keyword) || u.getLastName().toLowerCase().contains(keyword)
//					|| u.getCity().toLowerCase().contains(keyword) || u.getPhone().toLowerCase().contains(keyword)
//					|| u.getAgeGroup().toLowerCase().contains(keyword)
//					|| u.getStatus().toLowerCase().contains(keyword)) {
//				results.add(u);
//			}
//		}
//		return results;
//	}
//
////	@Override
////	public List<User> getAllUsers() {
////		// TODO Auto-generated method stub
////		return null;
////	}
//
//	@Override
//	public List<User> getAllUsers() {
//		// TODO Auto-generated method stub
//		return repo.getAllUsers();
//	}
//
//}
package myApp4;

import java.util.List;

public class UserServiceImpl implements IUserService {

    private final IUserRepository repo;

    public UserServiceImpl(IUserRepository repo) {
        this.repo = repo;
    }

    @Override
    public void addUser(User user) {
        if (repo.getUserById(user.getId()) != null) {
            throw new IllegalArgumentException("User ID already exists.");
        }
        repo.addUser(user);
    }

    @Override
    public void updateUser(User user) {
        if (repo.getUserById(user.getId()) == null) {
            throw new IllegalArgumentException("User not found: " + user.getId());
        }
        repo.updateUser(user);
    }

    @Override
    public void deleteUser(String userId) {
        repo.deleteUser(userId);
    }

    @Override
    public User getUserById(String userId) {
        return repo.getUserById(userId);
    }

    @Override
    public List<User> getAllUsers() {
        return repo.getAllUsers();
    }

    @Override
    public List<User> searchUsers(String keyword) {
        return repo.searchUsers(keyword);
    }
}
