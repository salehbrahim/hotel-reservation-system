package app;

import service.HotelSystem;
import model.Guest;
import model.Room;
import model.Reservation;

public class Main {

    public static void main(String[] args) {

        HotelSystem hotel = new HotelSystem();

        try {

            System.out.println("Total Guests: "
                    + hotel.getAllGuests().size());

            System.out.println("Total Rooms: "
                    + hotel.getAllRooms().size());

            System.out.println("Total Employees: "
                    + hotel.getAllEmployees().size());

            System.out.println("Total Reservations: "
                    + hotel.getAllReservations().size());

            Guest guest = hotel.findGuest(1);

            if (guest != null) {
                System.out.println("Guest: " + guest.getName());
            }

            Room room = hotel.findRoom(101);

            if (room != null) {
                System.out.println(room);
            }

            Reservation reservation = hotel.findReservation(999);

            if (reservation != null) {
                System.out.println("Reservation status: "
                        + reservation.getStatus());
            }

            System.out.println("Hotel System is working!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}