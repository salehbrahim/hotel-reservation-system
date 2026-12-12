package app;

import service.HotelSystem;
import model.Room;
import model.Guest;
import model.Reservation;
import exception.ReservationException;

public class Main {

	public static void main(String[] args) {

		HotelSystem hotel = new HotelSystem();

		Room room1 = new Room(101, "Single", 100);

		hotel.addRoom(room1);

		System.out.println(hotel.findRoom(101));

		Guest guest1 = new Guest(1, "Ahmed", "0911234567", "123456789012");
		hotel.addGuest(guest1);

		try {
			Reservation reservation1 = new Reservation(1, guest1, room1, "2026-12-15", "2026-12-20");

			hotel.createReservation(reservation1);

			hotel.viewReservations();

		} catch (ReservationException e) {
			System.out.println(e.getMessage());
		}

		System.out.println(hotel.findGuest(1).getName());
		
		try {
		    Reservation reservation2 = new Reservation(
		            2, guest1, room1,
		            "2026-12-18", "2026-12-23");

		    hotel.createReservation(reservation2);

		} catch (ReservationException e) {
		    System.out.println(e.getMessage());
		}
	
		try {
		    hotel.modifyReservation(
		            1, "2026-12-15", "2026-12-25");

		    hotel.viewReservations();

		} catch (ReservationException e) {
		    System.out.println(e.getMessage());
		}
	
		try {
		    Reservation reservation3 = new Reservation(
		            3, guest1, room1,
		            "2026-12-25", "2026-12-30");

		    hotel.createReservation(reservation3);

		    System.out.println("Reservation 3 created");

		    hotel.modifyReservation(
		            1, "2026-12-15", "2026-12-28");

		} catch (ReservationException e) {
		    System.out.println(e.getMessage());
		}

		hotel.viewReservations();
		
		try {
		    hotel.cancelReservation(1);

		    Reservation reservation4 = new Reservation(
		            4, guest1, room1,
		            "2026-12-15", "2026-12-25");

		    hotel.createReservation(reservation4);

		    System.out.println("Reservation 4 created");

		} catch (ReservationException e) {
		    System.out.println(e.getMessage());
		}

		hotel.viewReservations();
		
		try {
		    Reservation reservation5 = new Reservation(
		            5, guest1, room1,
		            "2026-12-31", "2026-12-28");

		    hotel.createReservation(reservation5);

		} catch (ReservationException e) {
		    System.out.println(e.getMessage());
		}
	
	
	
	
	
	
	
	
	
	
	}
	
}