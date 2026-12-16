package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import model.Room;
import service.HotelSystem;

public class RoomPanel extends JPanel {

    private final HotelSystem hotel;

    private final DefaultTableModel tableModel =
            new DefaultTableModel(
                    new String[]{"Room Number", "Type", "Price per Night", "Available"}, 0) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

    private final JTable table = new JTable(tableModel);

    public RoomPanel(HotelSystem hotel) {

        this.hotel = hotel;

        setLayout(new BorderLayout(10, 10));

        table.setRowHeight(30);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel();

        JButton addButton = new JButton("Add");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");
        JButton refreshButton = new JButton("Refresh");

        buttons.add(addButton);
        buttons.add(editButton);
        buttons.add(deleteButton);
        buttons.add(refreshButton);

        add(buttons, BorderLayout.SOUTH);

        addButton.addActionListener(e -> roomForm(false));
        editButton.addActionListener(e -> roomForm(true));
        deleteButton.addActionListener(e -> deleteRoom());
        refreshButton.addActionListener(e -> loadRooms());

        loadRooms();
    }

    private void loadRooms() {

        try {

            tableModel.setRowCount(0);

            for (Room room : hotel.getAllRooms()) {

                tableModel.addRow(new Object[]{
                        room.getRoomNumber(),
                        room.getRoomType(),
                        room.getPricePerNight(),
                        room.isAvailable() ? "Yes" : "No"
                });
            }

        } catch (Exception e) {
            showMessage(e.getMessage());
        }
    }

    private Integer selectedRoom() {

        int row = table.getSelectedRow();

        if (row == -1) {
            showMessage("Please select a room.");
            return null;
        }

        return (Integer) table.getValueAt(row, 0);
    }

    private void roomForm(boolean editing) {

        try {

            JTextField numberField = new JTextField();
            JTextField priceField = new JTextField();

            JComboBox<String> typeBox = new JComboBox<>(
                    new String[]{"Single", "Double", "Suite"});

            JCheckBox availableBox = new JCheckBox("Available", true);

            if (editing) {

                Integer number = selectedRoom();

                if (number == null) {
                    return;
                }

                Room room = hotel.findRoom(number);

                if (room == null) {
                    showMessage("Room not found.");
                    return;
                }

                numberField.setText(String.valueOf(room.getRoomNumber()));
                numberField.setEditable(false);

                priceField.setText(String.valueOf(room.getPricePerNight()));
                typeBox.setSelectedItem(room.getRoomType());
                availableBox.setSelected(room.isAvailable());
            }

            JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));

            form.add(new JLabel("Room Number:"));
            form.add(numberField);

            form.add(new JLabel("Room Type:"));
            form.add(typeBox);

            form.add(new JLabel("Price per Night:"));
            form.add(priceField);

            form.add(new JLabel("Status:"));
            form.add(availableBox);

            int option = JOptionPane.showConfirmDialog(
                    this, form,
                    editing ? "Edit Room" : "Add Room",
                    JOptionPane.OK_CANCEL_OPTION);

            if (option != JOptionPane.OK_OPTION) {
                return;
            }

            int number = Integer.parseInt(numberField.getText().trim());
            double price = Double.parseDouble(priceField.getText().trim());
            String type = (String) typeBox.getSelectedItem();

            if (number <= 0 || price <= 0 || !Double.isFinite(price)) {

                showMessage("Invalid room number or price.");
                return;
            }

            Room room = new Room(number, type, price);

            room.setAvailable(availableBox.isSelected());

            boolean success;

            if (editing) {
                success = hotel.updateRoom(room);
            } else {
                success = hotel.addRoom(room);
            }

            showMessage(success ? "Operation successful!" : "Operation failed.");

            loadRooms();

        } catch (NumberFormatException e) {

            showMessage("Please enter valid numbers.");

        } catch (Exception e) {

            showMessage(e.getMessage());
        }
    }

    private void deleteRoom() {

        Integer number = selectedRoom();

        if (number == null) {
            return;
        }

        int option = JOptionPane.showConfirmDialog(
                this,
                "Delete room " + number + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (option == JOptionPane.YES_OPTION) {

            try {

                boolean deleted = hotel.deleteRoom(number);

                showMessage(deleted ? "Room deleted!" : "Room not found.");

                loadRooms();

            } catch (Exception e) {

                showMessage(e.getMessage());
            }
        }
    }

    private void showMessage(String message) {

        JOptionPane.showMessageDialog(this, message);
    }
}