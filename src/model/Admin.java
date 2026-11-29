package model;

/**
 * System administrator who manages user accounts.
 */
public class Admin extends Employee {

    /**
     * Creates an administrator.
     *
     * @param id       database id (0 if not saved yet)
     * @param name     full name
     * @param phone    phone number
     * @param username login name
     * @param password password
     */
    public Admin(int id, String name, String phone, String username, String password) {
        super(id, name, phone, username, password);
    }

    @Override
    public String getRole() {
        return "Admin";
    }

    @Override
    public String getAllowedActions() {
        return "Manage user accounts";
    }
}
