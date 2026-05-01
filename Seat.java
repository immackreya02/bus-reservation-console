// ============================================================
// Seat.java
// Represents one seat on a bus.
// Handles berth-type pricing (lower +20%, upper -10%).
// ============================================================
public class Seat {

    private String seatNumber;
    private String berthType;  // "lower" or "upper"
    private boolean booked;

    public Seat(String seatNumber, String berthType) {
        this.seatNumber = seatNumber;
        this.berthType  = berthType;
        this.booked     = false;
    }

    // ---- Getters / Setters ----
    public String getSeatNumber() { return seatNumber; }
    public String getBerthType()  { return berthType; }
    public boolean isBooked()     { return booked; }
    public void book()            { booked = true; }
    public void cancel()          { booked = false; }

    // Calculate seat price based on berth type
    // Lower berth: +20%  |  Upper berth: -10%
    public double getPrice(double basePrice) {
        if ("lower".equalsIgnoreCase(berthType)) return basePrice * 1.20;
        else                                      return basePrice * 0.90;
    }

    // Single-cell display for seat layout
    public void printCell() {
        String label = seatNumber + "(" + berthType.charAt(0) + ")";
        String status = booked ? "BOOKED" : "FREE  ";
        System.out.printf(" [%-7s %-6s] ", label, status);
    }
}
