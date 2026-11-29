package model;

/**
 * Front-desk employee who handles guests and reservations.
 */
public class Receptionist extends Employee {

    /**
     * Creates a receptionist.
     *
     * @param id       database id (0 if not saved yet)
     * @param name     full name
     * @param phone    phone number
     * @param username login name
     * @param password password
     */
    public Receptionist(int id, String name, String phone, String username, String password) {
        super(id, name, phone, username, password);
    }

    @Override
    public String getRole() {
        return "Receptionist";
    }

    @Override
    public String getAllowedActions() {
        return "Search rooms, register guests, make/modify/cancel/search reservations, check-in, check-out";
    }
}
