import java.util.ArrayList;

public class Admin extends User {

    public Admin(String username, String password) {
        super(username, password, "admin");
    }

    // Display all registered customers
    public void viewAllCustomers(ArrayList<Customer> customers) {
        System.out.println("\n========== All Customers (" + customers.size() + ") ==========");
        if (customers.isEmpty()) {
            System.out.println("  No customers registered yet.");
            return;
        }
        for (Customer c : customers) {
            System.out.println("  Username : " + c.getUsername()
                + " | Name: "  + c.getName()
                + " | Phone: " + c.getPhone()
                + " | Email: " + c.getEmail()
                + " | Bookings: " + c.getBookingHistory().size());
        }
        System.out.println("=============================================");
    }

    // Display all reservations
    public void viewAllReservations(ArrayList<Reservation> reservations) {
        System.out.println("\n========== All Reservations (" + reservations.size() + ") ==========");
        if (reservations.isEmpty()) {
            System.out.println("  No reservations found.");
            return;
        }
        for (Reservation r : reservations) {
            r.displaySummary();
        }
        System.out.println("=================================================");
    }

    // Revenue report: total earnings from CONFIRMED reservations
    public void revenueReport(ArrayList<Reservation> reservations) {
        double total = 0;
        System.out.println("\n========== Revenue Report ==========");
        for (Reservation r : reservations) {
            if ("CONFIRMED".equals(r.getStatus())) {
                System.out.printf("  %-10s | Customer: %-12s | Bus: %-12s | Rs.%.2f%n",
                    r.getReservationId(), r.getCustomerUsername(),
                    r.getBusNumber(), r.getTotalFare());
                total += r.getTotalFare();
            }
        }
        System.out.println("------------------------------------");
        System.out.printf("  Total Revenue : Rs.%.2f%n", total);
        System.out.println("====================================");
    }

    // Average rating report for all buses
    public void busRatingsReport(ArrayList<Bus> buses) {
        System.out.println("\n========== Bus Ratings Report ==========");
        if (buses.isEmpty()) {
            System.out.println("  No buses added yet.");
            return;
        }
        for (Bus b : buses) {
            System.out.printf("  %-12s | %-20s | Avg Rating: %.1f / 5  (%d ratings)%n",
                b.getBusNumber(), b.getBusName(),
                b.getAverageRating(), b.getRatingCount());
        }
        System.out.println("========================================");
    }
}
