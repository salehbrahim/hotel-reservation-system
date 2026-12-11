
package model;

/**
 * Represents a hotel reservation.
 */
public class Reservation implements Printable{

    private int reservationId;
    private Guest guest;
    private Room room;
    private String checkInDate;
    private String checkOutDate;
    private String status;

    public Reservation(int reservationId, Guest guest,
                       Room room, String checkInDate,
                       String checkOutDate) {

        this.reservationId = reservationId;
        this.guest = guest;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.status = "Confirmed";
    }

    public int getReservationId() {
        return reservationId;
    }

    public Guest getGuest() {
        return guest;
    }

    public Room getRoom() {
        return room;
    }

    public String getCheckInDate() {
        return checkInDate;
    }

    public String getCheckOutDate() {
        return checkOutDate;
    }

    public String getStatus() {
        return status;
    }

    public void setCheckInDate(String checkInDate) {
        this.checkInDate = checkInDate;
    }

    public void setCheckOutDate(String checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public void cancelReservation() {
        this.status = "Cancelled";
    }
    @Override
    public void printDetails() {
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Guest: " + guest.getName());
        System.out.println("Room: " + room.getRoomNumber());
        System.out.println("Check In: " + checkInDate);
        System.out.println("Check Out: " + checkOutDate);
        System.out.println("Status: " + status);
    }
}
