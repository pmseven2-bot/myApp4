package myApp4;

import javax.swing.*;
import java.awt.*;

public class UserManagementFrame extends JFrame {

    public UserManagementFrame(UserController controller) {
        setTitle("User Management");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        add(new UIUserFormPanel(controller), BorderLayout.NORTH);
        add(new UIUserTablelPanel(controller), BorderLayout.CENTER);
    }
}