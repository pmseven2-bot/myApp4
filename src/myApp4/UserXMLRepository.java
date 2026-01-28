package myApp4;

import java.io.File;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;

import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class UserXMLRepository implements IUserRepository {

	private final String filePath;
	private Document document;

	public UserXMLRepository(String filePath) {
		this.filePath = filePath;
		loadDocument();
	}

	private void loadDocument() {
		try {
			File file = new File(filePath);
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			if (!file.exists()) {
				document = builder.newDocument();
				Element root = document.createElement("users");
				document.appendChild(root);
				save();
			} else {
				document = builder.parse(file);
			}

		} catch (Exception e) {
			throw new RuntimeException("Failed to load XML file", e);
		}

	}

	@Override
	public void addUser(User user) {
		Element root = document.getDocumentElement();
		Element UserAdd = document.createElement("user");

		UserAdd.setAttribute("id", user.getId());

		createElement("firstname", user.getFirstName(), UserAdd);
		createElement("lastname", user.getLastName(), UserAdd);
		createElement("city", user.getCity(), UserAdd);
		createElement("phone", user.getPhone(), UserAdd);
		createElement("status", user.getStatus(), UserAdd);
		createElement("ageGroup", user.getAgeGroup(), UserAdd);

		root.appendChild(UserAdd);
		save();
	}

	private void createElement(String tag, String value, Element parent) {
		Element El = document.createElement(tag);
		El.appendChild(document.createTextNode(value));
		parent.appendChild(El);

	}

	@Override
	public void deleteUser(String userId) {
		NodeList list = document.getElementsByTagName("user");

		for (int i = 0; i < list.getLength(); i++) {
			Element el = (Element) list.item(i);
			if (el.getAttribute("id").equals(userId)) {
				el.getParentNode().removeChild(el);
				break;
			}
		}
		save();
	}

	@Override
	public void updateUser(User user) {
		User existing = getUserById(user.getId());
		if (existing != null) {
			deleteUser(user.getId());
			addUser(user);
		}
	}

	@Override
	public User getUserById(String userId) {
		NodeList list = document.getElementsByTagName("user");

		for (int i = 0; i < list.getLength(); i++) {
			Element el = (Element) list.item(i);
			if (el.getAttribute("id").equals(userId)) {
				return parseUser(el);
			}
		}
		return null;
	}

	private User parseUser(Element el) {
		if (!el.hasAttribute("id"))
			return null;
		if (el.getAttribute("id").isEmpty())
			return null;
		String id = el.getAttribute("id");
		String firstName = getTagValue(el, "firstname");
		String lastName = getTagValue(el, "lastname");
		String city = getTagValue(el, "city");
		String phone = getTagValue(el, "phone");
		String ageGroup = getTagValue(el, "ageGroup");
		String status = getTagValue(el, "status");
		return new User(id, firstName, lastName, city, phone, ageGroup, status);
	}

	@Override
	public List<User> getAllUsers() {
		List<User> users = new ArrayList<>();
		NodeList list = document.getElementsByTagName("user");
		for (int i = 0; i < list.getLength(); i++) {
			Element el = (Element) list.item(i);
			// Skip empty or malformed <user> nodes
			if (!el.hasAttribute("id"))
				continue;
			if (el.getAttribute("id").isEmpty())
				continue;
			users.add(parseUser(el));
		}
		return users;
	}

	

	@Override
	public List<User> searchUsers(String keyword) {
		keyword = keyword.toLowerCase();
		List<User> results = new ArrayList<>();

		for (User u : getAllUsers()) {
			if (u.getFirstName().toLowerCase().contains(keyword) || u.getLastName().contains(keyword)
					|| u.getCity().contains(keyword) || u.getPhone().contains(keyword)
					|| u.getAgeGroup().contains(keyword) || u.getStatus().contains(keyword)) {
				results.add(u);
			}
		}
		return results;
	}

	private String getTagValue(Element parent, String tag) {
		NodeList list = parent.getElementsByTagName(tag);
		if (list == null || list.getLength() == 0 || list.item(0) == null) {
			return ""; // or return null
		}
		return list.item(0).getTextContent();

	}

	@Override
	public void save() {
		try {
			Transformer transformer = TransformerFactory.newInstance().newTransformer();
			transformer.setOutputProperty(OutputKeys.INDENT, "yes");

			DOMSource source = new DOMSource(document);
			StreamResult result = new StreamResult(new File(filePath));

			transformer.transform(source, result);

		} catch (Exception e) {
			throw new RuntimeException("Failed to save XML", e);
		}
	}
}
