package dao;

import model.Guest;
import java.sql.SQLException;

public class TestGuestDAO {

    public static void main(String[] args) {

        GuestDAO guestDAO = new GuestDAO();

        try {
        	boolean deleted = guestDAO.deleteGuest(11);

        	if (deleted) {
        	    System.out.println("Guest deleted successfully!");
        	} else {
        	    System.out.println("Guest not found!");
        	}

        	Guest guest = guestDAO.findGuest(11);

        	if (guest == null) {
        	    System.out.println("Deletion confirmed!");
        	}

        	System.out.println("Total Guests: "
        	        + guestDAO.getAllGuests().size());

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}