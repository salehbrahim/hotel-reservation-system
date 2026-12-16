package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;

import model.Reservation;
import model.Room;
import service.HotelSystem;

public class ReportPanel extends JPanel {

    private final HotelSystem hotel;

    private final JTextField dateField =
            new JTextField(LocalDate.now().toString(), 12);

    private final DefaultTableModel tableModel =
            new DefaultTableModel(new String[]{"Report", "Value"}, 0) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

    public ReportPanel(HotelSystem hotel) {

        this.hotel = hotel;

        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel();

        JButton refreshButton = new JButton("Generate Report");

        topPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        topPanel.add(dateField);
        topPanel.add(refreshButton);

        JTable table = new JTable(tableModel);

        table.setRowHeight(35);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        refreshButton.addActionListener(e -> loadReport());

        loadReport();
    }

    private void loadReport() {

        try {

            LocalDate date = LocalDate.parse(dateField.getText().trim());

            ArrayList<Room> rooms = hotel.getAllRooms();

            ArrayList<Reservation> reservations =
                    hotel.getAllReservations();

            int available = 0;
            int confirmed = 0;
            int cancelled = 0;

            HashSet<Integer> bookedRooms = new HashSet<>();

            for (Room room : rooms) {

                if (room.isAvailable()) {
                    available++;
                }
            }

            for (Reservation reservation : reservations) {

                if ("Confirmed".equals(reservation.getStatus())) {

                    confirmed++;

                    LocalDate checkIn =
                            LocalDate.parse(reservation.getCheckInDate());

                    LocalDate checkOut =
                            LocalDate.parse(reservation.getCheckOutDate());

                    if (!date.isBefore(checkIn) && date.isBefore(checkOut)) {

                        bookedRooms.add(
                                reservation.getRoom().getRoomNumber());
                    }

                } else if ("Cancelled".equals(reservation.getStatus())) {

                    cancelled++;
                }
            }

            double occupancy = rooms.isEmpty() ? 0 :

                    bookedRooms.size() * 100.0 / rooms.size();

            tableModel.setRowCount(0);

            tableModel.addRow(new Object[]{"Total Rooms", rooms.size()});

            tableModel.addRow(new Object[]{"Rooms in Service", available});

            tableModel.addRow(new Object[]{
                    "Rooms out of Service", rooms.size() - available});

            tableModel.addRow(new Object[]{
                    "Total Guests", hotel.getAllGuests().size()});

            tableModel.addRow(new Object[]{
                    "Total Reservations", reservations.size()});

            tableModel.addRow(new Object[]{
                    "Confirmed Reservations", confirmed});

            tableModel.addRow(new Object[]{
                    "Cancelled Reservations", cancelled});

            tableModel.addRow(new Object[]{
                    "Booked Rooms on Selected Date", bookedRooms.size()});

            tableModel.addRow(new Object[]{
                    "Booking Occupancy Rate", String.format("%.2f%%", occupancy)});

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}