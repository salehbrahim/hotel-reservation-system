package dao;

import database.DatabaseConnection;
import model.Guest;
import model.Room;
import model.Reservation;
import exception.ReservationException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class ReservationDAO {

    private static final String SELECT_SQL =
            "SELECT r.*, g.name, g.phone, g.national_id, "
            + "rm.room_type, rm.price_per_night, rm.available "
            + "FROM Reservations r "
            + "JOIN Guests g ON r.guest_id = g.guest_id "
            + "JOIN Rooms rm ON r.room_number = rm.room_number ";

    // Convert database record to Reservation object

    private Reservation createReservationObject(ResultSet rs)
            throws SQLException {

        Guest guest = new Guest(
                rs.getInt("guest_id"),
                rs.getString("name"),
                rs.getString("phone"),
                rs.getString("national_id")
        );

        Room room = new Room(
                rs.getInt("room_number"),
                rs.getString("room_type"),
                rs.getDouble("price_per_night")
        );

        room.setAvailable(rs.getBoolean("available"));

        Reservation reservation = new Reservation(
                rs.getInt("reservation_id"),
                guest,
                room,
                rs.getDate("check_in_date").toString(),
                rs.getDate("check_out_date").toString()
        );

        if ("Cancelled".equals(rs.getString("status"))) {
            reservation.cancelReservation();
        }

        return reservation;
    }

    // Get all reservations

    public ArrayList<Reservation> getAllReservations()
            throws SQLException {

        ArrayList<Reservation> reservations = new ArrayList<>();

        String sql = SELECT_SQL + "ORDER BY r.reservation_id";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                reservations.add(createReservationObject(rs));
            }
        }

        return reservations;
    }

    // Find reservation

    public Reservation findReservation(int reservationId)
            throws SQLException {

        String sql = SELECT_SQL + "WHERE r.reservation_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, reservationId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return createReservationObject(rs);
                }
            }
        }

        return null;
    }

    // Validate dates

    private void validateDates(String checkIn, String checkOut)
            throws ReservationException {

        if (checkIn == null || checkOut == null) {
            throw new ReservationException("Dates are required");
        }

        try {

            LocalDate start = LocalDate.parse(checkIn);
            LocalDate end = LocalDate.parse(checkOut);

            if (!start.isBefore(end)) {
                throw new ReservationException("Invalid dates");
            }

        } catch (DateTimeParseException e) {

            throw new ReservationException(
                    "Invalid date format. Use YYYY-MM-DD");
        }
    }

    // Check room availability

    private boolean checkAvailability(
            Connection con,
            int roomNumber,
            String checkIn,
            String checkOut,
            int excludedId) throws SQLException {

        String roomSql =
                "SELECT available FROM Rooms "
                + "WITH (UPDLOCK, HOLDLOCK) "
                + "WHERE room_number = ?";

        try (PreparedStatement ps = con.prepareStatement(roomSql)) {

            ps.setInt(1, roomNumber);

            try (ResultSet rs = ps.executeQuery()) {

                if (!rs.next() || !rs.getBoolean("available")) {
                    return false;
                }
            }
        }

        String sql =
                "SELECT COUNT(*) FROM Reservations "
                + "WHERE room_number = ? "
                + "AND status = 'Confirmed' "
                + "AND check_in_date < ? "
                + "AND check_out_date > ? "
                + "AND reservation_id <> ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, roomNumber);
            ps.setDate(2, java.sql.Date.valueOf(checkOut));
            ps.setDate(3, java.sql.Date.valueOf(checkIn));
            ps.setInt(4, excludedId);

            try (ResultSet rs = ps.executeQuery()) {

                rs.next();

                return rs.getInt(1) == 0;
            }
        }
    }

    public boolean isRoomAvailable(
            int roomNumber,
            String checkIn,
            String checkOut)
            throws SQLException, ReservationException {

        validateDates(checkIn, checkOut);

        try (Connection con = DatabaseConnection.getConnection()) {

            return checkAvailability(
                    con, roomNumber, checkIn, checkOut, -1);
        }
    }

    // Create reservation

    public boolean createReservation(Reservation reservation)
            throws SQLException, ReservationException {

        if (reservation == null
                || reservation.getGuest() == null
                || reservation.getRoom() == null) {

            throw new ReservationException(
                    "Reservation data is missing");
        }

        if (reservation.getReservationId() <= 0) {
            throw new ReservationException("Invalid reservation ID");
        }

        String checkIn = reservation.getCheckInDate();
        String checkOut = reservation.getCheckOutDate();

        validateDates(checkIn, checkOut);

        String sql =
                "INSERT INTO Reservations "
                + "(reservation_id, guest_id, room_number, "
                + "check_in_date, check_out_date, status) "
                + "VALUES (?, ?, ?, ?, ?, 'Confirmed')";

        try (Connection con = DatabaseConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                boolean available = checkAvailability(
                        con,
                        reservation.getRoom().getRoomNumber(),
                        checkIn,
                        checkOut,
                        -1
                );

                if (!available) {
                    throw new ReservationException(
                            "Room is not available");
                }

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setInt(1, reservation.getReservationId());
                    ps.setInt(2, reservation.getGuest().getId());
                    ps.setInt(3, reservation.getRoom().getRoomNumber());
                    ps.setDate(4, java.sql.Date.valueOf(checkIn));
                    ps.setDate(5, java.sql.Date.valueOf(checkOut));

                    boolean added = ps.executeUpdate() > 0;

                    con.commit();

                    return added;
                }

            } catch (SQLException | ReservationException e) {

                con.rollback();
                throw e;
            }
        }
    }

    // Modify reservation dates

    public boolean modifyReservation(
            int reservationId,
            String checkIn,
            String checkOut)
            throws SQLException, ReservationException {

        validateDates(checkIn, checkOut);

        Reservation reservation = findReservation(reservationId);

        if (reservation == null) {
            throw new ReservationException("Reservation not found");
        }

        if ("Cancelled".equals(reservation.getStatus())) {
            throw new ReservationException("Reservation is cancelled");
        }

        String sql =
                "UPDATE Reservations "
                + "SET check_in_date = ?, check_out_date = ? "
                + "WHERE reservation_id = ? "
                + "AND room_number = ? "
                + "AND status = 'Confirmed'";

        try (Connection con = DatabaseConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                int roomNumber = reservation.getRoom().getRoomNumber();

                boolean available = checkAvailability(
                        con,
                        roomNumber,
                        checkIn,
                        checkOut,
                        reservationId
                );

                if (!available) {
                    throw new ReservationException(
                            "Room is not available");
                }

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setDate(1, java.sql.Date.valueOf(checkIn));
                    ps.setDate(2, java.sql.Date.valueOf(checkOut));
                    ps.setInt(3, reservationId);
                    ps.setInt(4, roomNumber);

                    boolean updated = ps.executeUpdate() > 0;

                    con.commit();

                    return updated;
                }

            } catch (SQLException | ReservationException e) {

                con.rollback();
                throw e;
            }
        }
    }

    // Cancel reservation

    public boolean cancelReservation(int reservationId)
            throws SQLException {

        String sql =
                "UPDATE Reservations SET status = 'Cancelled' "
                + "WHERE reservation_id = ? "
                + "AND status = 'Confirmed'";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, reservationId);

            return ps.executeUpdate() > 0;
        }
    }
}