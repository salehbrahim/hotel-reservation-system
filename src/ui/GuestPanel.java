package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import model.Guest;
import service.HotelSystem;

public class GuestPanel extends JPanel {

    private final HotelSystem hotel;

    private final DefaultTableModel tableModel =
            new DefaultTableModel(
                    new String[]{"ID", "Name", "Phone", "National ID"}, 0) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

    private final JTable table = new JTable(tableModel);

    public GuestPanel(HotelSystem hotel) {

        this.hotel = hotel;

        setLayout(new BorderLayout(10, 10));

        table.setRowHeight(30);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel();

        JButton addButton = new JButton("Add");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");
        JButton searchButton = new JButton("Search");
        JButton refreshButton = new JButton("Refresh");

        buttons.add(addButton);
        buttons.add(editButton);
        buttons.add(deleteButton);
        buttons.add(searchButton);
        buttons.add(refreshButton);

        add(buttons, BorderLayout.SOUTH);

        addButton.addActionListener(e -> guestForm(false));
        editButton.addActionListener(e -> guestForm(true));
        deleteButton.addActionListener(e -> deleteGuest());
        searchButton.addActionListener(e -> searchGuest());
        refreshButton.addActionListener(e -> loadGuests());

        loadGuests();
    }

    private void loadGuests() {

        try {

            tableModel.setRowCount(0);

            for (Guest guest : hotel.getAllGuests()) {

                tableModel.addRow(new Object[]{
                        guest.getId(),
                        guest.getName(),
                        guest.getPhone(),
                        guest.getNationalId()
                });
            }

        } catch (Exception e) {
            showMessage(e.getMessage());
        }
    }

    private Integer selectedGuest() {

        int row = table.getSelectedRow();

        if (row == -1) {
            showMessage("Please select a guest.");
            return null;
        }

        return (Integer) table.getValueAt(row, 0);
    }

    private void guestForm(boolean editing) {

        try {

            JTextField idField = new JTextField();
            JTextField nameField = new JTextField();
            JTextField phoneField = new JTextField();
            JTextField nationalIdField = new JTextField();

            if (editing) {

                Integer id = selectedGuest();

                if (id == null) {
                    return;
                }

                Guest guest = hotel.findGuest(id);

                if (guest == null) {
                    showMessage("Guest not found.");
                    return;
                }

                idField.setText(String.valueOf(guest.getId()));
                idField.setEditable(false);

                nameField.setText(guest.getName());
                phoneField.setText(guest.getPhone());
                nationalIdField.setText(guest.getNationalId());
            }

            JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));

            form.add(new JLabel("Guest ID:"));
            form.add(idField);

            form.add(new JLabel("Name:"));
            form.add(nameField);

            form.add(new JLabel("Phone:"));
            form.add(phoneField);

            form.add(new JLabel("National ID:"));
            form.add(nationalIdField);

            int option = JOptionPane.showConfirmDialog(
                    this, form,
                    editing ? "Edit Guest" : "Add Guest",
                    JOptionPane.OK_CANCEL_OPTION);

            if (option != JOptionPane.OK_OPTION) {
                return;
            }

            int id = Integer.parseInt(idField.getText().trim());

            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String nationalId = nationalIdField.getText().trim();

            if (id <= 0 || name.isEmpty()
                    || phone.isEmpty() || nationalId.isEmpty()) {

                showMessage("Please enter valid guest details.");
                return;
            }

            Guest guest = new Guest(id, name, phone, nationalId);

            boolean success;

            if (editing) {
                success = hotel.updateGuest(guest);
            } else {
                success = hotel.addGuest(guest);
            }

            showMessage(success ? "Operation successful!" : "Operation failed.");

            loadGuests();

        } catch (NumberFormatException e) {

            showMessage("Invalid guest ID.");

        } catch (Exception e) {

            showMessage(e.getMessage());
        }
    }

    private void deleteGuest() {

        Integer id = selectedGuest();

        if (id == null) {
            return;
        }

        int option = JOptionPane.showConfirmDialog(
                this, "Delete guest " + id + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (option == JOptionPane.YES_OPTION) {

            try {

                boolean deleted = hotel.deleteGuest(id);

                showMessage(deleted ? "Guest deleted!" : "Guest not found.");

                loadGuests();

            } catch (Exception e) {

                showMessage(e.getMessage());
            }
        }
    }

    private void searchGuest() {

        String input = JOptionPane.showInputDialog(
                this, "Enter Guest ID:");

        if (input == null) {
            return;
        }

        try {

            int id = Integer.parseInt(input.trim());

            Guest guest = hotel.findGuest(id);

            if (guest == null) {

                showMessage("Guest not found.");

            } else {

                tableModel.setRowCount(0);

                tableModel.addRow(new Object[]{
                        guest.getId(),
                        guest.getName(),
                        guest.getPhone(),
                        guest.getNationalId()
                });
            }

        } catch (Exception e) {

            showMessage(e.getMessage());
        }
    }

    private void showMessage(String message) {

        JOptionPane.showMessageDialog(this, message);
    }
}