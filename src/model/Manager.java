
package model;

/**
 * Represents a manager in the hotel system.
 */
public class Manager extends Employee {

    public Manager(int id, String name, String phone,
                   String username, String password) {

        super(id, name, phone, username, password);
    }

    @Override
    public String getRole() {
        return "Manager";
    }
}
