
package model;

/**
 * Represents an employee in the hotel system.
 */
public abstract class Employee extends Person {

    private String username;
    private String password;

    public Employee(int id, String name, String phone,
                    String username, String password) {

        super(id, name, phone);

        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean login(String username, String password) {
        return this.username.equals(username)
                && this.password.equals(password);
    }
}
