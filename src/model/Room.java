package model;

/**
 * A hotel room. Its price depends on its {@link RoomType}.
 */
public class Room implements Printable {

    private int id;
    private int roomNumber;
    private RoomType type;

    /**
     * Creates a room.
     *
     * @param id         database id (0 if not saved yet)
     * @param roomNumber the number shown on the door, must be positive
     * @param type       the room type, must not be null
     * @throws IllegalArgumentException if the number is not positive or the type is null
     */
    public Room(int id, int roomNumber, RoomType type) {
        this.id = id;
        setRoomNumber(roomNumber);
        setType(type);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        if (roomNumber <= 0) {
            throw new IllegalArgumentException("Room number must be positive.");
        }
        this.roomNumber = roomNumber;
    }

    public RoomType getType() {
        return type;
    }

    public void setType(RoomType type) {
        if (type == null) {
            throw new IllegalArgumentException("Room type is required.");
        }
        this.type = type;
    }

    /**
     * Returns the price of one night in this room.
     *
     * @return price per night
     */
    public double getPricePerNight() {
        return type.getPricePerNight();
    }

    @Override
    public String getDetails() {
        return String.format("Room %d | %s | %.2f per night", roomNumber, type, getPricePerNight());
    }

    @Override
    public String toString() {
        return "Room " + roomNumber + " (" + type + ")";
    }
}
