package exception;

/**
 * Thrown when a reservation operation is not allowed, for example invalid dates,
 * a room that is already booked, or an illegal status change.
 */
public class ReservationException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Creates a new exception with a message describing the problem.
     *
     * @param message the reason the operation failed
     */
    public ReservationException(String message) {
        super(message);
    }
}
