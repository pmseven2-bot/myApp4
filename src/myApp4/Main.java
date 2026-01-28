package myApp4;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // 1. Repository (XML storage)
        	UserXMLRepository repo = new UserXMLRepository("users.xml");

            // 2. Service layer
        	IUserService service = new UserServiceImpl(repo);

            // 3. Controller
            UserController controller = new UserController(service);

            // 4. UI Window
            UserManagementFrame frame = new UserManagementFrame(controller);
            frame.setVisible(true);
        });
    }
}
