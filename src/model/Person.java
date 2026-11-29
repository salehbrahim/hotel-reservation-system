package model;

/**
 * Base class for every person in the system (guests and employees).
 * It holds the common attributes and forces subclasses to define their role.
 */
public abstract class Person {

    private int id;
    private String name;
    private String phone;

    /**
     * Creates a person.
     *
     * @param id    database id (use 0 for a new person that is not saved yet)
     * @param name  full name, must not be empty
     * @param phone phone number
     * @throws IllegalArgumentException if the name is empty
     */
    protected Person(int id, String name, String phone) {
        this.id = id;
        setName(name);
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    /**
     * Sets the name.
     *
     * @param name the new name, must not be empty
     * @throws IllegalArgumentException if the name is null or empty
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * Returns the role of this person in the system. Each subclass gives its own value.
     *
     * @return the role name
     */
    public abstract String getRole();

    @Override
    public String toString() {
        return name + " (" + getRole() + ")";
    }
}
