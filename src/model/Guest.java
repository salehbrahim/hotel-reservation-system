
package model;

/**
 * Represents a hotel guest.
 */
public class Guest extends Person {

    private String nationalId;

    public Guest(int id, String name, String phone,
                 String nationalId) {

        super(id, name, phone);
        this.nationalId = nationalId;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    @Override
    public String getRole() {
        return "Guest";
    }
}
