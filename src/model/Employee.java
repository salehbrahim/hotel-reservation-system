package model;

/**
 * Base class for users who log in to the system. Each concrete role defines
 * what it is allowed to do.
 */
public abstract class Employee extends Person {

    private String username;
    private String password;
    private boolean active;

    /**
     * Creates an employee account.
     *
     * @param id       database id (0 if not saved yet)
     * @param name     full name
     * @param phone    phone number
     * @param username login name, must not be empty
     * @param password password, must not be empty
     * @throws IllegalArgumentException if the username or password is empty
     */
    protected Employee(int id, String name, String phone, String username, String password) {
        super(id, name, phone);
        setUsername(username);
        setPassword(password);
        this.active = true;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty.");
        }
        this.username = username.trim();
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty.");
        }
        this.password = password;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Checks a password typed at login.
     *
     * @param input the typed password
     * @return true if it matches
     */
    public boolean checkPassword(String input) {
        return password.equals(input);
    }

    /**
     * Describes what this role is allowed to do in the system.
     *
     * @return the allowed actions as text
     */
    public abstract String getAllowedActions();
}
