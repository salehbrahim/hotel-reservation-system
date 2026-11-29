package model;

/**
 * A hotel guest. Guests do not use the system directly; the receptionist registers them.
 */
public class Guest extends Person implements Printable {

    private String idNumber;

    /**
     * Creates a guest.
     *
     * @param id       database id (0 if not saved yet)
     * @param name     full name
     * @param phone    phone number
     * @param idNumber national ID or passport number, must not be empty
     * @throws IllegalArgumentException if the name or the ID number is empty
     */
    public Guest(int id, String name, String phone, String idNumber) {
        super(id, name, phone);
        setIdNumber(idNumber);
    }

    public String getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(String idNumber) {
        if (idNumber == null || idNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("ID number cannot be empty.");
        }
        this.idNumber = idNumber.trim();
    }

    @Override
    public String getRole() {
        return "Guest";
    }

    @Override
    public String getDetails() {
        return "Guest: " + getName() + " | Phone: " + getPhone() + " | ID: " + idNumber;
    }
}
