
package model;

/**
 * Represents a Reception in the hotel system.
 */
public class Receptionist extends Employee {

    public Receptionist(int id, String name, String phone,
                        String username, String password) {

        super(id, name, phone, username, password);
    }

    @Override
    public String getRole() {
        return "Receptionist";
    }
}
