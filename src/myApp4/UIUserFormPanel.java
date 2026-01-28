package myApp4;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class UIUserFormPanel extends JPanel {
	private JTextField txtId;
	private JTextField txtlastName;
	private JTextField txtfirstName;
	private JTextField txtcity;
	private JTextField txtphone;
	private JTextField txtageGroup;
	private JTextField txtstatus;
	private JButton btnSave;

	private final UserController controller;

	public UIUserFormPanel(UserController controller) {
		this.controller = controller;
		initUI();
	}

	private void initUI() {
		setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(5, 5, 5, 5);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		txtId = new JTextField(15);
		txtfirstName = new JTextField(15);
		txtlastName = new JTextField(15);
		txtcity = new JTextField(15);
		txtphone = new JTextField(15);
		txtageGroup = new JTextField(15);
		txtstatus = new JTextField(15);

		btnSave = new JButton("Save User");
		btnSave.setEnabled(false);
		txtId.getDocument().addDocumentListener(new SimpleListener());
		txtfirstName.getDocument().addDocumentListener(new SimpleListener());
		txtlastName.getDocument().addDocumentListener(new SimpleListener());
		btnSave.addActionListener(e -> saveUser());

		gbc.gridx = 0;
		gbc.gridy = 0;
		add(new JLabel("User ID:"), gbc);
		gbc.gridx = 1;
		add(txtId, gbc);

		gbc.gridx = 0;
		gbc.gridy = 1;
		add(new JLabel("First Name:"), gbc);
		gbc.gridx = 1;
		add(txtfirstName, gbc);

		gbc.gridx = 0;
		gbc.gridy = 2;
		add(new JLabel("Last Name:"), gbc);
		gbc.gridx = 1;
		add(txtlastName, gbc);

		gbc.gridx = 0;
		gbc.gridy = 3;
		add(new JLabel("City:"), gbc);
		gbc.gridx = 1;
		add(txtcity, gbc);

		gbc.gridx = 0;
		gbc.gridy = 4;
		add(new JLabel("Phone:"), gbc);
		gbc.gridx = 1;
		add(txtphone, gbc);

		gbc.gridx = 0;
		gbc.gridy = 5;
		add(new JLabel("Age Group:"), gbc);
		gbc.gridx = 1;
		add(txtageGroup, gbc);

		gbc.gridx = 0;
		gbc.gridy = 6;
		add(new JLabel("Status:"), gbc);
		gbc.gridx = 1;
		add(txtstatus, gbc);

		gbc.gridx = 1;
		gbc.gridy = 7;
		add(btnSave, gbc);
	}

	private class SimpleListener implements javax.swing.event.DocumentListener {
		public void insertUpdate(javax.swing.event.DocumentEvent e) {
			checkFields();
		}

		public void removeUpdate(javax.swing.event.DocumentEvent e) {
			checkFields();
		}

		public void changedUpdate(javax.swing.event.DocumentEvent e) {
			checkFields();
		}
	}

	private void checkFields() {
		boolean ready = !txtId.getText().trim().isEmpty() && !txtfirstName.getText().trim().isEmpty()
				&& !txtlastName.getText().trim().isEmpty();
		btnSave.setEnabled(ready);
	}

	private void saveUser() {

		// Basic required fields
		if (txtId.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "User ID is required");
			return;
		}

		if (txtfirstName.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "First name is required");
			return;
		}

		if (txtlastName.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Last name is required");
			return;
		}

		// Optional but recommended: phone number format
		String phone = txtphone.getText().trim();
		if (!phone.matches("\\d{3}-\\d{3}-\\d{4}") && !phone.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Phone must be in format 555-123-4567");
			return;
		}

		// Optional: age group must be one of your categories
		String ageGroup = txtageGroup.getText().trim();
		if (!ageGroup.matches("(?i)(13-30|30-50|50\\+|50 and above)")) {
			JOptionPane.showMessageDialog(this, "Age group must be 13-30, 30-50, or 50+");
			return;
		}

		try {
			User user = new User(txtId.getText().trim(), txtfirstName.getText().trim(), txtlastName.getText().trim(),
					txtcity.getText().trim(), txtphone.getText().trim(), txtageGroup.getText().trim(),
					txtstatus.getText().trim());

			controller.addUser(user);

			JOptionPane.showMessageDialog(this, "User saved successfully");
			clearForm();

		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage());
		}
	}

	private void clearForm() {
		txtId.setText("");
		txtfirstName.setText("");
		txtlastName.setText("");
		txtcity.setText("");
		txtphone.setText("");
		txtageGroup.setText("");
		txtstatus.setText("");
	}
}
