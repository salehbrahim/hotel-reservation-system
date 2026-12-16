package dao;

import database.DatabaseConnection;
import model.Room;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class RoomDAO {

    public ArrayList<Room> getAllRooms() throws SQLException {

        ArrayList<Room> rooms = new ArrayList<>();

        String sql = "SELECT * FROM Rooms ORDER BY room_number";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Room room = new Room(
                    rs.getInt("room_number"),
                    rs.getString("room_type"),
                    rs.getDouble("price_per_night")
                );

                room.setAvailable(rs.getBoolean("available"));

                rooms.add(room);
            }
        }

        return rooms;
    }

    public boolean addRoom(Room room) throws SQLException {

        String sql = "INSERT INTO Rooms "
                + "(room_number, room_type, price_per_night, available) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, room.getRoomNumber());
            ps.setString(2, room.getRoomType());
            ps.setDouble(3, room.getPricePerNight());
            ps.setBoolean(4, room.isAvailable());

            return ps.executeUpdate() > 0;
        }
    }

    public Room findRoom(int roomNumber) throws SQLException {

        String sql = "SELECT * FROM Rooms WHERE room_number = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, roomNumber);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Room room = new Room(
                        rs.getInt("room_number"),
                        rs.getString("room_type"),
                        rs.getDouble("price_per_night")
                    );

                    room.setAvailable(rs.getBoolean("available"));

                    return room;
                }
            }
        }

        return null;
    }

    public boolean updateRoom(Room room) throws SQLException {

        String sql = "UPDATE Rooms SET room_type = ?, "
                + "price_per_night = ?, available = ? "
                + "WHERE room_number = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, room.getRoomType());
            ps.setDouble(2, room.getPricePerNight());
            ps.setBoolean(3, room.isAvailable());
            ps.setInt(4, room.getRoomNumber());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteRoom(int roomNumber) throws SQLException {

        String sql = "DELETE FROM Rooms WHERE room_number = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, roomNumber);

            return ps.executeUpdate() > 0;
        }
    }
}