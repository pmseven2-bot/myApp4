package myApp4;

import javax.swing.JPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class UIUserTablelPanel extends JPanel {

    private JTable table;
    private DefaultTableModel model;
    private JButton btnRefresh;
    private JButton btnDelete;

    private final UserController controller;

    public UIUserTablelPanel(UserController controller) {
        this.controller = controller;
        initUI();
        loadUsers();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new Object[]{"ID", "FirstName", "LastName", "City", "Phone" ,"AgeGroup","Status"}, 0);
        table = new JTable(model);

        btnRefresh = new JButton("Refresh");
        btnDelete = new JButton("Delete Selected");

        btnRefresh.addActionListener(e -> loadUsers());
        btnDelete.addActionListener(e -> deleteSelectedUser());

        JPanel topPanel = new JPanel();
        topPanel.add(btnRefresh);
        topPanel.add(btnDelete);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void loadUsers() {
        model.setRowCount(0);

        List<User> users = controller.getAllUsers();
        for (User u : users) {
            model.addRow(new Object[]{
                u.getId(),
                u.getFirstName(),
                u.getLastName(),
                u.getCity(),
                u.getPhone(),
                u.getAgeGroup(),
                u.getStatus()
            });
        }
    }

    private void deleteSelectedUser() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a user first");
            return;
        }

        String userId = model.getValueAt(row, 0).toString();

        try {
            controller.deleteUser(userId);
            loadUsers();
            JOptionPane.showMessageDialog(this, "User deleted");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}
