
package model;

/**
 * Represents a system administrator.
 */
public class Admin extends Employee {

    public Admin(int id, String name, String phone,
                 String username, String password) {

        super(id, name, phone, username, password);
    }

    @Override
    public String getRole() {
        return "Admin";
    }
}
