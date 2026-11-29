package model;

/**
 * Contract for objects that can describe themselves as readable text.
 * It is implemented by unrelated classes (Guest, Room, Reservation).
 */
public interface Printable {

    /**
     * Returns a readable description of the object.
     *
     * @return the details as text
     */
    String getDetails();
}
