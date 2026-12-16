package dao;

import model.Reservation;
import model.Guest;
import model.Room;
import exception.ReservationException;

import java.util.ArrayList;

public class TestReservationDAO {

    public static void main(String[] args) {

        ReservationDAO reservationDAO = new ReservationDAO();

        try {

            // Test 1: Display reservations

            ArrayList<Reservation> reservations =
                    reservationDAO.getAllReservations();

            for (Reservation reservation : reservations) {
                reservation.printDetails();
                System.out.println("--------------------");
            }

            System.out.println("Total Reservations: "
                    + reservations.size());

            // Test 2: Find existing reservation

            Reservation reservation =
                    reservationDAO.findReservation(1);

            if (reservation != null) {
                System.out.println("Reservation found!");
            }

            // Test 3: Find missing reservation

            if (reservationDAO.findReservation(999) == null) {
                System.out.println("Missing reservation test passed!");
            }

            // Test 4: Check booked room

            boolean available = reservationDAO.isRoomAvailable(
                    101, "2026-12-16", "2026-12-18");

            System.out.println("Room 101 available: " + available);

            // Test 5: Check free dates

            available = reservationDAO.isRoomAvailable(
                    101, "2027-01-10", "2027-01-15");

            System.out.println("Room 101 free dates: " + available);

            // Test 6: Check unavailable room

            available = reservationDAO.isRoomAvailable(
                    303, "2027-01-10", "2027-01-15");

            System.out.println("Room 303 available: " + available);

            // Test 7: Invalid dates

            try {

                reservationDAO.isRoomAvailable(
                        101, "2027-01-20", "2027-01-10");

                System.out.println("Invalid dates test FAILED!");

            } catch (ReservationException e) {

                System.out.println("Invalid dates test: "
                        + e.getMessage());
            }

            // Test 8: Create reservation

            GuestDAO guestDAO = new GuestDAO();
            RoomDAO roomDAO = new RoomDAO();

            Guest guest = guestDAO.findGuest(1);
            Room room = roomDAO.findRoom(101);

            if (reservationDAO.findReservation(999) != null
                    || reservationDAO.findReservation(998) != null) {

                System.out.println("Test reservation already exists.");
                return;
            }

            Reservation newReservation = new Reservation(
                    999,
                    guest,
                    room,
                    "2027-02-01",
                    "2027-02-05"
            );

            boolean created =
                    reservationDAO.createReservation(newReservation);

            System.out.println("Reservation created: " + created);

            if (!created) {
                return;
            }

            // Test 9: Prevent overlapping reservations

            try {

                Reservation duplicate = new Reservation(
                        998,
                        guest,
                        room,
                        "2027-02-03",
                        "2027-02-07"
                );

                boolean duplicateCreated =
                        reservationDAO.createReservation(duplicate);

                if (duplicateCreated) {

                    System.out.println("Overlap test FAILED!");
                    reservationDAO.cancelReservation(998);
                }

            } catch (ReservationException e) {

                System.out.println("Overlap test: "
                        + e.getMessage());
            }

            // Test 10: Modify reservation

            boolean modified = reservationDAO.modifyReservation(
                    999,
                    "2027-02-01",
                    "2027-02-10"
            );

            System.out.println("Reservation modified: " + modified);

            Reservation updatedReservation =
                    reservationDAO.findReservation(999);

            if (updatedReservation != null) {
                updatedReservation.printDetails();
            }

            // Test 11: Cancel reservation

            boolean cancelled =
                    reservationDAO.cancelReservation(999);

            System.out.println("Reservation cancelled: " + cancelled);

            // Test 12: Check availability after cancellation

            boolean availableAgain =
                    reservationDAO.isRoomAvailable(
                            101,
                            "2027-02-01",
                            "2027-02-10"
                    );

            System.out.println("Room available again: "
                    + availableAgain);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}