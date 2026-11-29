package model;

/**
 * Hotel manager who maintains the rooms and reviews reservation reports.
 */
public class Manager extends Employee {

    /**
     * Creates a manager.
     *
     * @param id       database id (0 if not saved yet)
     * @param name     full name
     * @param phone    phone number
     * @param username login name
     * @param password password
     */
    public Manager(int id, String name, String phone, String username, String password) {
        super(id, name, phone, username, password);
    }

    @Override
    public String getRole() {
        return "Manager";
    }

    @Override
    public String getAllowedActions() {
        return "Manage rooms, view reservation reports";
    }
}
