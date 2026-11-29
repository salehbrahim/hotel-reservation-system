package model;

/**
 * The types of rooms the hotel offers, each with a price per night.
 */
public enum RoomType {
    SINGLE(50.0),
    DOUBLE(80.0),
    SUITE(150.0);

    private final double pricePerNight;

    RoomType(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    /**
     * Returns the price of one night for this room type.
     *
     * @return price per night
     */
    public double getPricePerNight() {
        return pricePerNight;
    }
}
