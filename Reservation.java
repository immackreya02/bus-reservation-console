// ============================================================
// Reservation.java
// Stores all booking details for one trip.
// Includes boarding point, dropping point, and passengers.
// ============================================================
import java.util.ArrayList;

public class Reservation {

    private String reservationId;
    private String customerUsername;
    private String busNumber;
    private String routeId;
    private String travelDate;
    private String boardingPoint;   // chosen by customer during booking
    private String droppingPoint;   // chosen by customer during booking
    private ArrayList<Passenger> passengers;
    private double totalFare;
    private String status;          // CONFIRMED  |  CANCELLED  |  WAITLIST

    public Reservation(String reservationId, String customerUsername,
                       String busNumber, String routeId, String travelDate,
                       String boardingPoint, String droppingPoint) {
        this.reservationId    = reservationId;
        this.customerUsername = customerUsername;
        this.busNumber        = busNumber;
        this.routeId          = routeId;
        this.travelDate       = travelDate;
        this.boardingPoint    = boardingPoint;
        this.droppingPoint    = droppingPoint;
        this.passengers       = new ArrayList<>();
        this.totalFare        = 0;
        this.status           = "CONFIRMED";
    }

    // ---- Getters / Setters ----
    public String getReservationId()    { return reservationId; }
    public String getCustomerUsername() { return customerUsername; }
    public String getBusNumber()        { return busNumber; }
    public String getRouteId()          { return routeId; }
    public String getTravelDate()       { return travelDate; }
    public String getBoardingPoint()    { return boardingPoint; }
    public String getDroppingPoint()    { return droppingPoint; }
    public ArrayList<Passenger> getPassengers() { return passengers; }
    public double getTotalFare()        { return totalFare; }
    public String getStatus()           { return status; }

    public void setStatus(String status)    { this.status = status; }
    public void setTotalFare(double fare)   { this.totalFare = fare; }

    // Add a passenger and accumulate fare
    public void addPassenger(Passenger p, double fare) {
        passengers.add(p);
        totalFare += fare;
    }

    // One-line summary (used in admin/history lists)
    public void displaySummary() {
        System.out.printf("  %-10s | Customer: %-12s | Bus: %-10s | Route: %-6s"
            + " | Date: %-12s | Passengers: %d | Fare: Rs.%.2f | Status: %s%n",
            reservationId, customerUsername, busNumber, routeId,
            travelDate, passengers.size(), totalFare, status);
    }

    // Full detail view (for booking history and bill)
    public void displayDetailed() {
        System.out.println("  ============================================");
        System.out.println("  Reservation ID : " + reservationId);
        System.out.println("  Bus Number     : " + busNumber);
        System.out.println("  Route ID       : " + routeId);
        System.out.println("  Travel Date    : " + travelDate);
        System.out.println("  Boarding Point : " + boardingPoint);
        System.out.println("  Dropping Point : " + droppingPoint);
        System.out.println("  Status         : " + status);
        System.out.println("  Passengers:");
        for (Passenger p : passengers) {
            System.out.println("    - " + p.getName()
                + " | Age: " + p.getAge()
                + " | Type: " + p.getType()
                + " | Seat: " + p.getSeatNumber());
        }
        System.out.printf ("  Total Fare     : Rs.%.2f%n", totalFare);
        System.out.println("  ============================================");
    }

    // CSV: resId,customer,busNo,routeId,date,boarding,dropping,fare,status,p1csv;p2csv;
    public String toCSV() {
        StringBuilder pData = new StringBuilder();
        for (Passenger p : passengers) pData.append(p.toCSV()).append(";");
        return reservationId + "," + customerUsername + "," + busNumber + ","
             + routeId + "," + travelDate + "," + boardingPoint + ","
             + droppingPoint + "," + totalFare + "," + status + "," + pData;
    }
}
