package service;

import model.Room;
import model.Guest;
import model.Reservation;
import exception.ReservationException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * Manages hotel rooms, guests and reservations.
 */
public class HotelSystem {

	private Room[] rooms;
	private Guest[] guests;
	private Reservation[] reservations;

	private int roomCount;
	private int guestCount;
	private int reservationCount;

	public HotelSystem() {
		rooms = new Room[100];
		guests = new Guest[500];
		reservations = new Reservation[1000];

		roomCount = 0;
		guestCount = 0;
		reservationCount = 0;

	}

	// اضافة غرفة

	public void addRoom(Room room) {
		if (roomCount < rooms.length) {
			rooms[roomCount] = room;
			roomCount++;
		}
	}

	// البحث عن غرفة

	public Room findRoom(int roomNumber) {
		for (int i = 0; i < roomCount; i++) {
			if (rooms[i].getRoomNumber() == roomNumber) {
				return rooms[i];
			}
		}
		return null;

	}

	// اضافه نزيل

	public void addGuest(Guest guest) {
		if (guestCount < guests.length) {
			guests[guestCount] = guest;
			guestCount++;
		}
	}

	// البحث عن نزيل

	public Guest findGuest(int guestId) {
		for (int i = 0; i < guestCount; i++) {
			if (guests[i].getId() == guestId) {
				return guests[i];
			}
		}
		return null;
	}

	// انشاء حجز

	public void createReservation(Reservation reservation) throws ReservationException {

		if (reservation == null) {
		    throw new ReservationException("Reservation is null");
		}
		
		if (reservation.getRoom() == null ||
			    reservation.getGuest() == null) {

			    throw new ReservationException("Room or guest is missing");
			}
		
		if (reservation.getReservationId() <= 0) {
		    throw new ReservationException("Invalid reservation ID");
		}
		
		validateDates(reservation.getCheckInDate(), reservation.getCheckOutDate());

		if (findReservation(reservation.getReservationId()) != null) {
			throw new ReservationException("Reservation ID already exists");
		}
		
		if (findRoom(reservation.getRoom().getRoomNumber()) == null) {
		    throw new ReservationException("Room not found");
		}
		
		if (findGuest(reservation.getGuest().getId()) == null) {
		    throw new ReservationException("Guest not found");
		}

		if (reservationCount >= reservations.length) {
			throw new ReservationException("Reservation list is full");
		}

		if (!isRoomAvailable(reservation.getRoom().getRoomNumber(), reservation.getCheckInDate(),
				reservation.getCheckOutDate(), -1)) {

			throw new ReservationException("Room is not available");
		}

		reservations[reservationCount] = reservation;
		reservationCount++;
	}

	// إلغاء الحجز

	public void cancelReservation(int reservationId) throws ReservationException {

		Reservation reservation = findReservation(reservationId);

		if (reservation == null) {
			throw new ReservationException("Reservation not found");
		}

		reservation.cancelReservation();
	}

	// البحث عن حجز

	public Reservation findReservation(int reservationId) {

		for (int i = 0; i < reservationCount; i++) {

			if (reservations[i].getReservationId() == reservationId) {
				return reservations[i];
			}
		}

		return null;
	}

	// تعديل تاريخ الدخول وتاريخ الخروج للحجز

	public void modifyReservation(int reservationId, String checkInDate, String checkOutDate)
			throws ReservationException {

		Reservation reservation = findReservation(reservationId);

		if (reservation == null) {
			throw new ReservationException("Reservation not found");
		}

		if (reservation.getStatus().equals("Cancelled")) {
			throw new ReservationException("Reservation is cancelled");
		}

		validateDates(checkInDate, checkOutDate);

		if (!isRoomAvailable(reservation.getRoom().getRoomNumber(), checkInDate, checkOutDate, reservationId)) {

			throw new ReservationException("Room is not available");
		}

		reservation.setCheckInDate(checkInDate);
		reservation.setCheckOutDate(checkOutDate);
	}

	// عرض جميع الحجوزات

	public void viewReservations() {

		for (int i = 0; i < reservationCount; i++) {

			reservations[i].printDetails();

			System.out.println("----------------");
		}
	}

	// التاكد من ان الغرفه محجوزه ام لا

	public boolean isRoomAvailable(int roomNumber, String checkInDate, String checkOutDate, int excludedReservationId) {

		LocalDate start = LocalDate.parse(checkInDate);
		LocalDate end = LocalDate.parse(checkOutDate);

		for (int i = 0; i < reservationCount; i++) {

			Reservation r = reservations[i];

			if (r.getRoom().getRoomNumber() == roomNumber && !r.getStatus().equals("Cancelled")
					&& r.getReservationId() != excludedReservationId) {

				LocalDate oldStart = LocalDate.parse(r.getCheckInDate());
				LocalDate oldEnd = LocalDate.parse(r.getCheckOutDate());

				if (start.isBefore(oldEnd) && end.isAfter(oldStart)) {
					return false;
				}
			}
		}

		return true;
	}
	// للتحقق من التواريخ

	private void validateDates(String checkInDate, String checkOutDate) throws ReservationException {
		
		if (checkInDate == null || checkOutDate == null) {
		    throw new ReservationException("Dates are required");
		}
		try {

			LocalDate start = LocalDate.parse(checkInDate);
			LocalDate end = LocalDate.parse(checkOutDate);

			if (!start.isBefore(end)) {
				throw new ReservationException("Invalid dates");
			}

		} catch (DateTimeParseException e) {

			throw new ReservationException("Invalid date format. Use YYYY-MM-DD");
		}
	}

}