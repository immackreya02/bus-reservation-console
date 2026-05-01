// ============================================================
// Route.java
// Represents a travel route between two cities.
// Holds boarding points, dropping points, and base fare.
// ============================================================
import java.util.ArrayList;

public class Route {

    private String routeId;
    private String source;
    private String destination;
    private double distanceKm;
    private double basePrice;          // base fare per adult seat

    // Boarding and dropping stops along this route
    private ArrayList<String> boardingPoints;
    private ArrayList<String> droppingPoints;

    public Route(String routeId, String source, String destination,
                 double distanceKm, double basePrice) {
        this.routeId     = routeId;
        this.source      = source;
        this.destination = destination;
        this.distanceKm  = distanceKm;
        this.basePrice   = basePrice;
        this.boardingPoints = new ArrayList<>();
        this.droppingPoints = new ArrayList<>();
    }

    // ---- Getters ----
    public String getRouteId()             { return routeId; }
    public String getSource()              { return source; }
    public String getDestination()         { return destination; }
    public double getDistanceKm()          { return distanceKm; }
    public double getBasePrice()           { return basePrice; }
    public ArrayList<String> getBoardingPoints() { return boardingPoints; }
    public ArrayList<String> getDroppingPoints() { return droppingPoints; }

    // Add a boarding / dropping stop
    public void addBoardingPoint(String point) { boardingPoints.add(point); }
    public void addDroppingPoint(String point) { droppingPoints.add(point); }

    // Print route details
    public void display() {
        System.out.println("  Route ID  : " + routeId);
        System.out.println("  From      : " + source + "  -->  " + destination);
        System.out.println("  Distance  : " + distanceKm + " km");
        System.out.println("  Base Price: Rs." + basePrice);
        System.out.println("  Boarding  : " + boardingPoints);
        System.out.println("  Dropping  : " + droppingPoints);
        System.out.println("  ------------------------------------------");
    }

    // CSV: routeId,source,destination,distanceKm,basePrice,bp1|bp2|,dp1|dp2|
    public String toCSV() {
        StringBuilder bp = new StringBuilder();
        for (String p : boardingPoints) bp.append(p).append("|");
        StringBuilder dp = new StringBuilder();
        for (String p : droppingPoints) dp.append(p).append("|");
        return routeId + "," + source + "," + destination + ","
             + distanceKm + "," + basePrice + ","
             + bp.toString() + "," + dp.toString();
    }

    // Reload boarding/dropping from CSV tokens
    public void loadPoints(String bpToken, String dpToken) {
        if (bpToken != null) {
            for (String p : bpToken.split("\\|")) if (!p.isEmpty()) boardingPoints.add(p);
        }
        if (dpToken != null) {
            for (String p : dpToken.split("\\|")) if (!p.isEmpty()) droppingPoints.add(p);
        }
    }
}
