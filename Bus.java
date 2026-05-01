// ============================================================
// Bus.java
// Represents a bus assigned to a route.
// Uses HashMap for seat management, Queue for waitlist,
// ArrayList for amenities, and stores ratings.
// ============================================================
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class Bus {

    private String busNumber;
    private String busName;
    private String routeId;
    private String departureTime;
    private int    totalSeats;

    // Seat number -> Seat object
    private HashMap<String, Seat> seatMap;

    // AC, WiFi, Charging, etc.
    private ArrayList<String> amenities;

    // Waitlist: customers waiting if bus is full
    private Queue<String> waitlist;

    // Ratings given by customers (1-5)
    private ArrayList<Integer> ratings;

    // ---- Constructor ----
    public Bus(String busNumber, String busName, String routeId,
               String departureTime, int totalSeats) {
        this.busNumber     = busNumber;
        this.busName       = busName;
        this.routeId       = routeId;
        this.departureTime = departureTime;
        this.totalSeats    = totalSeats;
        this.seatMap       = new HashMap<>();
        this.amenities     = new ArrayList<>();
        this.waitlist      = new LinkedList<>();
        this.ratings       = new ArrayList<>();
        createSeats();
    }

    // Create seats: first half = lower berth, second half = upper berth
    private void createSeats() {
        int half = totalSeats / 2;
        for (int i = 1; i <= totalSeats; i++) {
            String num  = "S" + i;
            String type = (i <= half) ? "lower" : "upper";
            seatMap.put(num, new Seat(num, type));
        }
    }

    // ---- Getters ----
    public String getBusNumber()     { return busNumber; }
    public String getBusName()       { return busName; }
    public String getRouteId()       { return routeId; }
    public String getDepartureTime() { return departureTime; }
    public int    getTotalSeats()    { return totalSeats; }
    public HashMap<String, Seat> getSeatMap()  { return seatMap; }
    public ArrayList<String> getAmenities()    { return amenities; }
    public Queue<String> getWaitlist()         { return waitlist; }

    public void addAmenity(String amenity) { amenities.add(amenity); }

    // Count available (unbooked) seats
    public int availableSeats() {
        int count = 0;
        for (Seat s : seatMap.values()) if (!s.isBooked()) count++;
        return count;
    }

    // Book a seat by number; returns false if already booked
    public boolean bookSeat(String seatNumber) {
        Seat seat = seatMap.get(seatNumber);
        if (seat == null || seat.isBooked()) return false;
        seat.book();
        return true;
    }

    // Cancel a seat; returns false if not booked
    public boolean cancelSeat(String seatNumber) {
        Seat seat = seatMap.get(seatNumber);
        if (seat == null || !seat.isBooked()) return false;
        seat.cancel();
        return true;
    }

    // Add customer to waitlist when bus is full
    public void addToWaitlist(String customerUsername) {
        waitlist.add(customerUsername);
        System.out.println("  Bus is full. You have been added to the waitlist.");
    }

    // Remove and return next customer from waitlist (null if empty)
    public String pollWaitlist() {
        return waitlist.poll();
    }

    // ---- Ratings ----
    public void addRating(int rating) {
        if (rating >= 1 && rating <= 5) ratings.add(rating);
    }

    public double getAverageRating() {
        if (ratings.isEmpty()) return 0.0;
        int sum = 0;
        for (int r : ratings) sum += r;
        return (double) sum / ratings.size();
    }

    public int getRatingCount() { return ratings.size(); }

    // Load ratings from a saved pipe-separated token
    public void loadRatings(String token) {
        if (token == null || token.isEmpty()) return;
        for (String r : token.split("\\|")) {
            if (!r.isEmpty()) {
                try { ratings.add(Integer.parseInt(r.trim())); }
                catch (NumberFormatException ignored) {}
            }
        }
    }

    // Load booked-seat numbers from a saved pipe-separated token
    public void loadBookedSeats(String token) {
        if (token == null || token.isEmpty()) return;
        for (String sn : token.split("\\|")) {
            if (!sn.isEmpty()) bookSeat(sn.trim());
        }
    }

    // Print seat layout in a grid (4 seats per row)
    public void displaySeatLayout() {
        System.out.println("\n  ===== Seat Layout: " + busName + " =====");
        System.out.println("  Format: [SeatNo(L/U) FREE/BOOKED]  L=Lower U=Upper");
        System.out.println("  -------------------------------------------------");
        int col = 0;
        // Sort by seat number for consistent display
        for (int i = 1; i <= totalSeats; i++) {
            Seat s = seatMap.get("S" + i);
            if (s != null) {
                s.printCell();
                col++;
                if (col % 4 == 0) System.out.println();
            }
        }
        System.out.println();
        System.out.println("  Available: " + availableSeats() + " / " + totalSeats);
        System.out.println("  -------------------------------------------------");
    }

    // Print bus summary
    public void display() {
        System.out.println("  Bus No    : " + busNumber + "  |  " + busName);
        System.out.println("  Route ID  : " + routeId + "  |  Departs: " + departureTime);
        System.out.println("  Amenities : " + amenities);
        System.out.println("  Available : " + availableSeats() + " / " + totalSeats + " seats");
        System.out.printf ("  Rating    : %.1f / 5  (%d reviews)%n",
                           getAverageRating(), getRatingCount());
        System.out.println("  ------------------------------------------");
    }

    // CSV: busNumber,busName,routeId,departureTime,totalSeats,
    //      amenity1|amenity2|,bookedSeat1|bookedSeat2|,rating1|rating2|
    public String toCSV() {
        StringBuilder amen   = new StringBuilder();
        StringBuilder booked = new StringBuilder();
        StringBuilder rats   = new StringBuilder();

        for (String a : amenities) amen.append(a).append("|");
        for (int i = 1; i <= totalSeats; i++) {
            Seat s = seatMap.get("S" + i);
            if (s != null && s.isBooked()) booked.append("S" + i).append("|");
        }
        for (int r : ratings) rats.append(r).append("|");

        return busNumber + "," + busName + "," + routeId + "," + departureTime + ","
             + totalSeats + "," + amen + "," + booked + "," + rats;
    }
}
