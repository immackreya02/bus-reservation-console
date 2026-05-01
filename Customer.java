// ============================================================
// Customer.java
// Extends User. Holds customer profile and booking history.
// ============================================================
import java.util.ArrayList;

public class Customer extends User {

    private String name;
    private String phone;
    private String email;

    // Stores reservation IDs for this customer's bookings
    private ArrayList<String> bookingHistory;

    public Customer(String username, String password,
                    String name, String phone, String email) {
        super(username, password, "customer");
        this.name    = name;
        this.phone   = phone;
        this.email   = email;
        this.bookingHistory = new ArrayList<>();
    }

    // ---- Getters ----
    public String getName()  { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public ArrayList<String> getBookingHistory() { return bookingHistory; }

    // Add / remove a reservation ID from history
    public void addBooking(String reservationId) {
        bookingHistory.add(reservationId);
    }
    public void removeBooking(String reservationId) {
        bookingHistory.remove(reservationId);
    }

    // Print customer profile to console
    public void showProfile() {
        System.out.println("\n========== My Profile ==========");
        System.out.println("  Name     : " + name);
        System.out.println("  Username : " + username);
        System.out.println("  Phone    : " + phone);
        System.out.println("  Email    : " + email);
        System.out.println("  Bookings : " + bookingHistory.size());
        System.out.println("=================================");
    }

    // CSV: username,password,customer,name,phone,email,resId1|resId2|...
    @Override
    public String toCSV() {
        StringBuilder history = new StringBuilder();
        for (String id : bookingHistory) {
            history.append(id).append("|");
        }
        return username + "," + password + ",customer,"
             + name + "," + phone + "," + email + ","
             + history.toString();
    }

    // Rebuild booking history from saved CSV token
    public void loadHistory(String historyToken) {
        if (historyToken == null || historyToken.isEmpty()) return;
        for (String id : historyToken.split("\\|")) {
            if (!id.isEmpty()) bookingHistory.add(id);
        }
    }
}
