package dao;

import model.Room;
import java.sql.SQLException;
import java.util.ArrayList;

public class TestRoomDAO {

    public static void main(String[] args) {

        RoomDAO roomDAO = new RoomDAO();

        try {

            // Display all rooms
            ArrayList<Room> rooms = roomDAO.getAllRooms();

            for (Room room : rooms) {
                System.out.println(room);
            }

            System.out.println("Total Rooms: " + rooms.size());

            // Check test room
            if (roomDAO.findRoom(999) != null) {
                System.out.println("Test room already exists.");
                return;
            }

            // Add room
            Room newRoom = new Room(999, "Single", 200);

            boolean added = roomDAO.addRoom(newRoom);

            System.out.println("Room added: " + added);

            if (!added) {
                return;
            }

            // Find room
            Room room = roomDAO.findRoom(999);

            if (room != null) {

                System.out.println("Room found: " + room);

                // Update room
                room.setPricePerNight(300);
                room.setRoomType("Double");
                room.setAvailable(false);

                boolean updated = roomDAO.updateRoom(room);

                System.out.println("Room updated: " + updated);

                System.out.println(roomDAO.findRoom(999));
            }

            // Delete test room
            boolean deleted = roomDAO.deleteRoom(999);

            System.out.println("Room deleted: " + deleted);

            System.out.println("Total Rooms: "
                    + roomDAO.getAllRooms().size());

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
