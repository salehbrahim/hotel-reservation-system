package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

import model.Guest;
import model.Room;
import model.Reservation;
import service.HotelSystem;

public class ReservationPanel extends JPanel {

    private final HotelSystem hotel;

    private final DefaultTableModel tableModel =
            new DefaultTableModel(new String[]{
                    "ID", "Guest", "Room", "Check In", "Check Out", "Status"
            }, 0) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

    private final JTable table = new JTable(tableModel);

    public ReservationPanel(HotelSystem hotel) {

        this.hotel = hotel;

        setLayout(new BorderLayout(10, 10));

        table.setRowHeight(30);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel();

        JButton createButton = new JButton("Create");
        JButton modifyButton = new JButton("Modify");
        JButton cancelButton = new JButton("Cancel Reservation");
        JButton availabilityButton = new JButton("Available Rooms");
        JButton refreshButton = new JButton("Refresh");

        buttons.add(createButton);
        buttons.add(modifyButton);
        buttons.add(cancelButton);
        buttons.add(availabilityButton);
        buttons.add(refreshButton);

        add(buttons, BorderLayout.SOUTH);

        createButton.addActionListener(e -> createReservation());
        modifyButton.addActionListener(e -> modifyReservation());
        cancelButton.addActionListener(e -> cancelReservation());
        availabilityButton.addActionListener(e -> checkAvailability());
        refreshButton.addActionListener(e -> loadReservations());

        loadReservations();
    }

    private void loadReservations() {

        try {

            tableModel.setRowCount(0);

            for (Reservation reservation : hotel.getAllReservations()) {

                tableModel.addRow(new Object[]{
                        reservation.getReservationId(),
                        reservation.getGuest().getName(),
                        reservation.getRoom().getRoomNumber(),
                        reservation.getCheckInDate(),
                        reservation.getCheckOutDate(),
                        reservation.getStatus()
                });
            }

        } catch (Exception e) {

            showMessage(e.getMessage());
        }
    }

    private Integer selectedReservation() {

        int row = table.getSelectedRow();

        if (row == -1) {

            showMessage("Please select a reservation.");
            return null;
        }

        return (Integer) table.getValueAt(row, 0);
    }

    private void createReservation() {

        try {

            JTextField idField = new JTextField();
            JTextField guestField = new JTextField();
            JTextField roomField = new JTextField();

            JTextField checkInField = new JTextField(
                    LocalDate.now().toString());

            JTextField checkOutField = new JTextField(
                    LocalDate.now().plusDays(1).toString());

            JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));

            form.add(new JLabel("Reservation ID:"));
            form.add(idField);

            form.add(new JLabel("Guest ID:"));
            form.add(guestField);

            form.add(new JLabel("Room Number:"));
            form.add(roomField);

            form.add(new JLabel("Check In (YYYY-MM-DD):"));
            form.add(checkInField);

            form.add(new JLabel("Check Out (YYYY-MM-DD):"));
            form.add(checkOutField);

            int option = JOptionPane.showConfirmDialog(
                    this, form, "Create Reservation",
                    JOptionPane.OK_CANCEL_OPTION);

            if (option != JOptionPane.OK_OPTION) {
                return;
            }

            int id = Integer.parseInt(idField.getText().trim());

            Guest guest = hotel.findGuest(
                    Integer.parseInt(guestField.getText().trim()));

            Room room = hotel.findRoom(
                    Integer.parseInt(roomField.getText().trim()));

            if (id <= 0) {
                showMessage("Invalid reservation ID.");
                return;
            }

            if (guest == null || room == null) {
                showMessage("Guest or room not found.");
                return;
            }

            Reservation reservation = new Reservation(
                    id,
                    guest,
                    room,
                    checkInField.getText().trim(),
                    checkOutField.getText().trim());

            boolean created = hotel.createReservation(reservation);

            showMessage(created
                    ? "Reservation created!"
                    : "Reservation not created.");

            loadReservations();

        } catch (NumberFormatException e) {

            showMessage("Please enter valid numbers.");

        } catch (Exception e) {

            showMessage(e.getMessage());
        }
    }

    private void modifyReservation() {

        Integer id = selectedReservation();

        if (id == null) {
            return;
        }

        try {

            Reservation reservation = hotel.findReservation(id);

            if (reservation == null) {
                showMessage("Reservation not found.");
                return;
            }

            if ("Cancelled".equals(reservation.getStatus())) {

                showMessage("Cannot modify a cancelled reservation.");
                return;
            }

            JTextField checkInField = new JTextField(
                    reservation.getCheckInDate());

            JTextField checkOutField = new JTextField(
                    reservation.getCheckOutDate());

            JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));

            form.add(new JLabel("Check In:"));
            form.add(checkInField);

            form.add(new JLabel("Check Out:"));
            form.add(checkOutField);

            int option = JOptionPane.showConfirmDialog(
                    this, form, "Modify Reservation",
                    JOptionPane.OK_CANCEL_OPTION);

            if (option != JOptionPane.OK_OPTION) {
                return;
            }

            boolean modified = hotel.modifyReservation(
                    id,
                    checkInField.getText().trim(),
                    checkOutField.getText().trim());

            showMessage(modified
                    ? "Reservation modified!"
                    : "Modification failed.");

            loadReservations();

        } catch (Exception e) {

            showMessage(e.getMessage());
        }
    }

    private void cancelReservation() {

        Integer id = selectedReservation();

        if (id == null) {
            return;
        }

        int option = JOptionPane.showConfirmDialog(
                this,
                "Cancel reservation " + id + "?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION);

        if (option == JOptionPane.YES_OPTION) {

            try {

                boolean cancelled = hotel.cancelReservation(id);

                showMessage(cancelled
                        ? "Reservation cancelled!"
                        : "Cancellation failed.");

                loadReservations();

            } catch (Exception e) {

                showMessage(e.getMessage());
            }
        }
    }

    private void checkAvailability() {

        JTextField checkInField = new JTextField(
                LocalDate.now().toString());

        JTextField checkOutField = new JTextField(
                LocalDate.now().plusDays(1).toString());

        JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));

        form.add(new JLabel("Check In:"));
        form.add(checkInField);

        form.add(new JLabel("Check Out:"));
        form.add(checkOutField);

        int option = JOptionPane.showConfirmDialog(
                this, form, "Check Available Rooms",
                JOptionPane.OK_CANCEL_OPTION);

        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            String checkIn = checkInField.getText().trim();
            String checkOut = checkOutField.getText().trim();

            if (!LocalDate.parse(checkIn).isBefore(
                    LocalDate.parse(checkOut))) {

                showMessage("Invalid dates.");
                return;
            }

            StringBuilder result = new StringBuilder();

            for (Room room : hotel.getAllRooms()) {

                if (hotel.isRoomAvailable(
                        room.getRoomNumber(), checkIn, checkOut)) {

                    result.append("Room: ")
                          .append(room.getRoomNumber())
                          .append(" | ")
                          .append(room.getRoomType())
                          .append(" | Price: ")
                          .append(room.getPricePerNight())
                          .append("\n");
                }
            }

            if (result.length() == 0) {

                showMessage("No available rooms.");

            } else {

                JTextArea textArea = new JTextArea(result.toString(), 12, 30);
                textArea.setEditable(false);

                JOptionPane.showMessageDialog(
                        this,
                        new JScrollPane(textArea),
                        "Available Rooms",
                        JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (Exception e) {

            showMessage(e.getMessage());
        }
    }

    private void showMessage(String message) {

        JOptionPane.showMessageDialog(this, message);
    }
}