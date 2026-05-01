// ============================================================
// FileHandler.java
// Reads and writes all data to text files in CSV format.
// Files: users.txt, routes.txt, buses.txt,
//        reservations.txt, reviews.txt
// ============================================================
import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    // File names
    private static final String USERS_FILE        = "users.txt";
    private static final String ROUTES_FILE       = "routes.txt";
    private static final String BUSES_FILE        = "buses.txt";
    private static final String RESERVATIONS_FILE = "reservations.txt";
    private static final String REVIEWS_FILE      = "reviews.txt";

    // ==========================================================
    // SAVE METHODS
    // ==========================================================

    // Save admin + all customers to users.txt
    public static void saveUsers(ArrayList<Customer> customers, Admin admin) {
        try (FileWriter fw = new FileWriter(USERS_FILE)) {
            fw.write(admin.toCSV() + "\n");
            for (Customer c : customers) fw.write(c.toCSV() + "\n");
        } catch (IOException e) {
            System.out.println("  [Error] Could not save users: " + e.getMessage());
        }
    }

    // Save all routes to routes.txt
    public static void saveRoutes(ArrayList<Route> routes) {
        try (FileWriter fw = new FileWriter(ROUTES_FILE)) {
            for (Route r : routes) fw.write(r.toCSV() + "\n");
        } catch (IOException e) {
            System.out.println("  [Error] Could not save routes: " + e.getMessage());
        }
    }

    // Save all buses to buses.txt
    public static void saveBuses(ArrayList<Bus> buses) {
        try (FileWriter fw = new FileWriter(BUSES_FILE)) {
            for (Bus b : buses) fw.write(b.toCSV() + "\n");
        } catch (IOException e) {
            System.out.println("  [Error] Could not save buses: " + e.getMessage());
        }
    }

    // Save all reservations to reservations.txt
    public static void saveReservations(ArrayList<Reservation> reservations) {
        try (FileWriter fw = new FileWriter(RESERVATIONS_FILE)) {
            for (Reservation r : reservations) fw.write(r.toCSV() + "\n");
        } catch (IOException e) {
            System.out.println("  [Error] Could not save reservations: " + e.getMessage());
        }
    }

    // Append one review line to reviews.txt
    public static void appendReview(String customerUsername, String busNumber,
                                    int rating, String comment) {
        try (FileWriter fw = new FileWriter(REVIEWS_FILE, true)) {
            fw.write(customerUsername + "," + busNumber + "," + rating + "," + comment + "\n");
        } catch (IOException e) {
            System.out.println("  [Error] Could not save review: " + e.getMessage());
        }
    }

    // ==========================================================
    // LOAD METHODS
    // ==========================================================

    // Load admin from users.txt (first admin line); return default if not found
    public static Admin loadAdmin() {
        File f = new File(USERS_FILE);
        if (!f.exists()) return new Admin("admin", "admin123");
        try (BufferedReader br = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",", -1);
                if (p.length >= 3 && "admin".equals(p[2])) {
                    return new Admin(p[0], p[1]);
                }
            }
        } catch (IOException e) {
            System.out.println("  [Error] Could not load admin: " + e.getMessage());
        }
        return new Admin("admin", "admin123"); // default credentials
    }

    // Load all customers from users.txt
    // CSV: username,password,customer,name,phone,email,historyToken
    public static ArrayList<Customer> loadCustomers() {
        ArrayList<Customer> list = new ArrayList<>();
        File f = new File(USERS_FILE);
        if (!f.exists()) return list;
        try (BufferedReader br = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",", -1);
                if (p.length >= 6 && "customer".equals(p[2])) {
                    Customer c = new Customer(p[0], p[1], p[3], p[4], p[5]);
                    if (p.length > 6) c.loadHistory(p[6]);
                    list.add(c);
                }
            }
        } catch (IOException e) {
            System.out.println("  [Error] Could not load customers: " + e.getMessage());
        }
        return list;
    }

    // Load all routes from routes.txt
    // CSV: routeId,source,destination,distanceKm,basePrice,bpToken,dpToken
    public static ArrayList<Route> loadRoutes() {
        ArrayList<Route> list = new ArrayList<>();
        File f = new File(ROUTES_FILE);
        if (!f.exists()) return list;
        try (BufferedReader br = new BufferedReader(new FileReader(ROUTES_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",", -1);
                if (p.length >= 5) {
                    Route r = new Route(p[0], p[1], p[2],
                        Double.parseDouble(p[3]), Double.parseDouble(p[4]));
                    if (p.length > 6) r.loadPoints(p[5], p[6]);
                    list.add(r);
                }
            }
        } catch (IOException e) {
            System.out.println("  [Error] Could not load routes: " + e.getMessage());
        }
        return list;
    }

    // Load all buses from buses.txt
    // CSV: busNumber,busName,routeId,departureTime,totalSeats,amenToken,bookedToken,ratingToken
    public static ArrayList<Bus> loadBuses() {
        ArrayList<Bus> list = new ArrayList<>();
        File f = new File(BUSES_FILE);
        if (!f.exists()) return list;
        try (BufferedReader br = new BufferedReader(new FileReader(BUSES_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",", -1);
                if (p.length >= 5) {
                    Bus bus = new Bus(p[0], p[1], p[2], p[3], Integer.parseInt(p[4]));
                    // amenities
                    if (p.length > 5 && !p[5].isEmpty())
                        for (String a : p[5].split("\\|"))
                            if (!a.isEmpty()) bus.addAmenity(a);
                    // booked seats
                    if (p.length > 6) bus.loadBookedSeats(p[6]);
                    // ratings
                    if (p.length > 7) bus.loadRatings(p[7]);
                    list.add(bus);
                }
            }
        } catch (IOException e) {
            System.out.println("  [Error] Could not load buses: " + e.getMessage());
        }
        return list;
    }

    // Load all reservations from reservations.txt
    // CSV: resId,customer,busNo,routeId,date,boarding,dropping,fare,status,passengerData
    public static ArrayList<Reservation> loadReservations() {
        ArrayList<Reservation> list = new ArrayList<>();
        File f = new File(RESERVATIONS_FILE);
        if (!f.exists()) return list;
        try (BufferedReader br = new BufferedReader(new FileReader(RESERVATIONS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",", 10); // limit to 10 to keep passenger block intact
                if (p.length >= 9) {
                    Reservation res = new Reservation(
                        p[0], p[1], p[2], p[3], p[4], p[5], p[6]);
                    res.setTotalFare(Double.parseDouble(p[7]));
                    res.setStatus(p[8]);
                    // Rebuild passengers
                    if (p.length > 9 && !p[9].isEmpty()) {
                        for (String psgCsv : p[9].split(";")) {
                            if (!psgCsv.isEmpty()) {
                                String[] pd = psgCsv.split(",", -1);
                                if (pd.length >= 4) {
                                    Passenger psg = new Passenger(
                                        pd[0], Integer.parseInt(pd[1]), pd[3]);
                                    res.addPassenger(psg, 0); // fare stored in totalFare
                                }
                            }
                        }
                    }
                    list.add(res);
                }
            }
        } catch (IOException e) {
            System.out.println("  [Error] Could not load reservations: " + e.getMessage());
        }
        return list;
    }
}
