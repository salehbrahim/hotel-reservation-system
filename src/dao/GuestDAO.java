package dao;

import database.DatabaseConnection;
import model.Guest;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class GuestDAO {

    public ArrayList<Guest> getAllGuests() throws SQLException {

        ArrayList<Guest> guests = new ArrayList<>();

        String sql = "SELECT * FROM Guests";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Guest guest = new Guest(
                    rs.getInt("guest_id"),
                    rs.getString("name"),
                    rs.getString("phone"),
                    rs.getString("national_id")
                );

                guests.add(guest);
            }
        }

        return guests;
    }
    
    public boolean addGuest(Guest guest) throws SQLException {

        String sql = "INSERT INTO Guests "
                + "(guest_id, name, phone, national_id) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, guest.getId());
            ps.setString(2, guest.getName());
            ps.setString(3, guest.getPhone());
            ps.setString(4, guest.getNationalId());

            return ps.executeUpdate() > 0;
        }
    }
    
    public Guest findGuest(int guestId) throws SQLException {

        String sql = "SELECT * FROM Guests WHERE guest_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, guestId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Guest(
                        rs.getInt("guest_id"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("national_id")
                    );
                }
            }
        }

        return null;
    }
    
    public boolean updateGuest(Guest guest) throws SQLException {

        String sql = "UPDATE Guests SET name = ?, "
                + "phone = ?, national_id = ? "
                + "WHERE guest_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, guest.getName());
            ps.setString(2, guest.getPhone());
            ps.setString(3, guest.getNationalId());
            ps.setInt(4, guest.getId());

            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean deleteGuest(int guestId) throws SQLException {

        String sql = "DELETE FROM Guests WHERE guest_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, guestId);

            return ps.executeUpdate() > 0;
        }
    }
    
    
    
}