package model;

import exception.ReservationException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * A booking of one room by one guest for a range of dates.
 * The status changes only through {@link #checkIn()}, {@link #checkOut()} and {@link #cancel()}.
 */
public class Reservation implements Printable {

    private int id;
    private Guest guest;
    private Room room;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private ReservationStatus status;

    /**
     * Creates a new reservation with status BOOKED.
     *
     * @param guest        the guest, must not be null
     * @param room         the room, must not be null
     * @param checkInDate  arrival date
     * @param checkOutDate departure date, must be after arrival
     * @throws ReservationException if any value is missing or the dates are invalid
     */
    public Reservation(Guest guest, Room room, LocalDate checkInDate, LocalDate checkOutDate)
            throws ReservationException {
        this(0, guest, room, checkInDate, checkOutDate, ReservationStatus.BOOKED);
    }

    /**
     * Creates a reservation with a known id and status (used when loading from the database).
     *
     * @param id           database id
     * @param guest        the guest, must not be null
     * @param room         the room, must not be null
     * @param checkInDate  arrival date
     * @param checkOutDate departure date, must be after arrival
     * @param status       current status
     * @throws ReservationException if any value is missing or the dates are invalid
     */
    public Reservation(int id, Guest guest, Room room, LocalDate checkInDate,
                       LocalDate checkOutDate, ReservationStatus status) throws ReservationException {
        if (guest == null || room == null) {
            throw new ReservationException("A reservation needs a guest and a room.");
        }
        validateDates(checkInDate, checkOutDate);
        this.id = id;
        this.guest = guest;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.status = status;
    }

    private static void validateDates(LocalDate in, LocalDate out) throws ReservationException {
        if (in == null || out == null) {
            throw new ReservationException("Check-in and check-out dates are required.");
        }
        if (!out.isAfter(in)) {
            throw new ReservationException("Check-out must be after check-in.");
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Guest getGuest() {
        return guest;
    }

    public Room getRoom() {
        return room;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    /**
     * Returns true while the reservation still occupies its room (BOOKED or CHECKED_IN).
     *
     * @return true if the reservation is active
     */
    public boolean isActive() {
        return status == ReservationStatus.BOOKED || status == ReservationStatus.CHECKED_IN;
    }

    /**
     * Returns the number of nights of the stay.
     *
     * @return number of nights
     */
    public int getNights() {
        return (int) ChronoUnit.DAYS.between(checkInDate, checkOutDate);
    }

    /**
     * Returns the price of the whole stay.
     *
     * @return nights multiplied by the room price
     */
    public double getTotalPrice() {
        return getNights() * room.getPricePerNight();
    }

    /**
     * Changes the dates of a booked reservation.
     *
     * @param newIn  new arrival date
     * @param newOut new departure date, must be after arrival
     * @throws ReservationException if the reservation is not BOOKED or the dates are invalid
     */
    public void modifyDates(LocalDate newIn, LocalDate newOut) throws ReservationException {
        if (status != ReservationStatus.BOOKED) {
            throw new ReservationException("Only booked reservations can be modified.");
        }
        validateDates(newIn, newOut);
        this.checkInDate = newIn;
        this.checkOutDate = newOut;
    }

    /**
     * Marks the guest as arrived.
     *
     * @throws ReservationException if the reservation is not BOOKED
     */
    public void checkIn() throws ReservationException {
        if (status != ReservationStatus.BOOKED) {
            throw new ReservationException("Only booked reservations can be checked in.");
        }
        status = ReservationStatus.CHECKED_IN;
    }

    /**
     * Marks the guest as departed.
     *
     * @throws ReservationException if the guest is not checked in
     */
    public void checkOut() throws ReservationException {
        if (status != ReservationStatus.CHECKED_IN) {
            throw new ReservationException("Only checked-in guests can be checked out.");
        }
        status = ReservationStatus.CHECKED_OUT;
    }

    /**
     * Cancels the reservation.
     *
     * @throws ReservationException if the reservation is not BOOKED
     */
    public void cancel() throws ReservationException {
        if (status != ReservationStatus.BOOKED) {
            throw new ReservationException("Only booked reservations can be cancelled.");
        }
        status = ReservationStatus.CANCELLED;
    }

    @Override
    public String getDetails() {
        return String.format("Reservation #%d | %s | %s | %s to %s (%d nights) | Total: %.2f | %s",
                id, guest.getName(), room, checkInDate, checkOutDate, getNights(),
                getTotalPrice(), status);
    }

    @Override
    public String toString() {
        return getDetails();
    }
}
