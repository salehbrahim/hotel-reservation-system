package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Arrays;

import model.*;
import service.HotelSystem;

public class EmployeePanel extends JPanel {

    private final HotelSystem hotel;
    private final Employee currentUser;

    private final DefaultTableModel tableModel =
            new DefaultTableModel(
                    new String[]{"ID", "Name", "Phone", "Username", "Role"}, 0) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

    private final JTable table = new JTable(tableModel);

    public EmployeePanel(HotelSystem hotel, Employee currentUser) {

        this.hotel = hotel;
        this.currentUser = currentUser;

        if (!"Admin".equals(currentUser.getRole())) {
            throw new IllegalArgumentException("Access denied");
        }

        setLayout(new BorderLayout(10, 10));

        table.setRowHeight(30);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel();

        JButton addButton = new JButton("Add");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");
        JButton passwordButton = new JButton("Change Password");
        JButton refreshButton = new JButton("Refresh");

        buttons.add(addButton);
        buttons.add(editButton);
        buttons.add(deleteButton);
        buttons.add(passwordButton);
        buttons.add(refreshButton);

        add(buttons, BorderLayout.SOUTH);

        addButton.addActionListener(e -> employeeForm(false));
        editButton.addActionListener(e -> employeeForm(true));
        deleteButton.addActionListener(e -> deleteEmployee());
        passwordButton.addActionListener(e -> changePassword());
        refreshButton.addActionListener(e -> loadEmployees());

        loadEmployees();
    }

    private void loadEmployees() {

        try {

            tableModel.setRowCount(0);

            for (Employee employee : hotel.getAllEmployees()) {

                tableModel.addRow(new Object[]{
                        employee.getId(),
                        employee.getName(),
                        employee.getPhone(),
                        employee.getUsername(),
                        employee.getRole()
                });
            }

        } catch (Exception e) {
            showMessage(e.getMessage());
        }
    }

    private Integer selectedId() {

        int row = table.getSelectedRow();

        if (row == -1) {
            showMessage("Please select an employee.");
            return null;
        }

        return (Integer) table.getValueAt(row, 0);
    }

    private void employeeForm(boolean editing) {

        JPasswordField passwordField = new JPasswordField();

        try {

            Employee old = null;

            if (editing) {
                Integer id = selectedId();

                if (id == null) {
                    return;
                }

                old = hotel.findEmployee(id);

                if (old == null) {
                    showMessage("Employee not found.");
                    return;
                }
            }

            JTextField idField = new JTextField();
            JTextField nameField = new JTextField();
            JTextField phoneField = new JTextField();
            JTextField usernameField = new JTextField();

            JComboBox<String> roleBox = new JComboBox<>(
                    new String[]{"Admin", "Manager", "Receptionist"});

            if (editing) {

                idField.setText(String.valueOf(old.getId()));
                idField.setEditable(false);

                nameField.setText(old.getName());
                phoneField.setText(old.getPhone());
                usernameField.setText(old.getUsername());

                roleBox.setSelectedItem(old.getRole());

                if (old.getId() == currentUser.getId()) {
                    roleBox.setEnabled(false);
                }
            }

            JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));

            form.add(new JLabel("ID:"));
            form.add(idField);

            form.add(new JLabel("Name:"));
            form.add(nameField);

            form.add(new JLabel("Phone:"));
            form.add(phoneField);

            form.add(new JLabel("Username:"));
            form.add(usernameField);

            form.add(new JLabel("Role:"));
            form.add(roleBox);

            if (!editing) {

                form.add(new JLabel("Password:"));
                form.add(passwordField);
            }

            int option = JOptionPane.showConfirmDialog(
                    this, form,
                    editing ? "Edit Employee" : "Add Employee",
                    JOptionPane.OK_CANCEL_OPTION);

            if (option != JOptionPane.OK_OPTION) {
                return;
            }

            int id = Integer.parseInt(idField.getText().trim());

            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String username = usernameField.getText().trim();
            String role = (String) roleBox.getSelectedItem();

            if (id <= 0 || name.isEmpty()
                    || phone.isEmpty() || username.isEmpty()) {

                showMessage("Please enter valid employee details.");
                return;
            }

            Employee employee;

            switch (role) {

                case "Admin":
                    employee = new Admin(id, name, phone, username, null);
                    break;

                case "Manager":
                    employee = new Manager(id, name, phone, username, null);
                    break;

                default:
                    employee = new Receptionist(
                            id, name, phone, username, null);
            }

            boolean success;

            if (editing) {

                success = hotel.updateEmployee(employee);

            } else {

                char[] password = passwordField.getPassword();

                try {

                    if (password.length < 8) {
                        showMessage("Use at least 8 characters.");
                        return;
                    }

                    success = hotel.addEmployee(
                            employee, new String(password));

                } finally {
                    Arrays.fill(password, '\0');
                }
            }

            showMessage(success ? "Operation successful!" : "Operation failed.");

            loadEmployees();

        } catch (Exception e) {
            showMessage(e.getMessage());

        } finally {
            passwordField.setText("");
        }
    }

    private void deleteEmployee() {

        Integer id = selectedId();

        if (id == null) {
            return;
        }

        if (id == currentUser.getId()) {
            showMessage("You cannot delete your own account.");
            return;
        }

        int option = JOptionPane.showConfirmDialog(
                this, "Delete this employee?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (option == JOptionPane.YES_OPTION) {

            try {

                boolean deleted = hotel.deleteEmployee(id);

                showMessage(deleted ? "Employee deleted!" : "Employee not found.");

                loadEmployees();

            } catch (Exception e) {
                showMessage(e.getMessage());
            }
        }
    }

    private void changePassword() {

        Integer id = selectedId();

        if (id == null) {
            return;
        }

        JPasswordField field = new JPasswordField();

        int option = JOptionPane.showConfirmDialog(
                this, field, "Enter New Password",
                JOptionPane.OK_CANCEL_OPTION);

        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        char[] password = field.getPassword();

        try {

            if (password.length < 8) {
                showMessage("Use at least 8 characters.");
                return;
            }

            boolean changed = hotel.changePassword(
                    id, new String(password));

            showMessage(changed ? "Password changed!" : "Employee not found.");

        } catch (Exception e) {
            showMessage(e.getMessage());

        } finally {

            Arrays.fill(password, '\0');
            field.setText("");
        }
    }

    private void showMessage(String message) {

        JOptionPane.showMessageDialog(this, message);
    }
}