import exception.ReservationException;
import java.time.LocalDate;
import model.Admin;
import model.Employee;
import model.Guest;
import model.Manager;
import model.Printable;
import model.Receptionist;
import model.Reservation;
import model.Room;
import model.RoomType;

/**
 * Step 1 test: creates a few objects and prints them to the console.
 */
public class Main {

    public static void main(String[] args) {
        // Polymorphism: one array of Employee, each object behaves according to its own class.
        Employee[] staff = {
            new Admin(1, "System Admin", "0910000001", "admin", "admin123"),
            new Manager(2, "Hotel Manager", "0910000002", "manager", "manager123"),
            new Receptionist(3, "Front Desk", "0910000003", "reception", "rec123")
        };
        for (Employee e : staff) {
            System.out.println(e.getRole() + " -> " + e.getAllowedActions());
        }

        Guest guest = new Guest(1, "Ali Ahmed", "0921234567", "A12345");
        Room room = new Room(1, 201, RoomType.DOUBLE);

        try {
            Reservation res = new Reservation(guest, room,
                    LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 23));
            System.out.println(res.getDetails());
            res.checkIn();
            System.out.println("After check-in: " + res.getStatus());
            res.cancel(); // not allowed now, goes to the catch block
        } catch (ReservationException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Polymorphism with the interface
        Printable[] items = { guest, room };
        for (Printable p : items) {
            System.out.println(p.getDetails());
        }
    }
}
