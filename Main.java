import java.util.*;

public class Main {
    
    static ArrayList<Customer>    customers    = new ArrayList<>();
    static ArrayList<Bus>         buses        = new ArrayList<>();
    static ArrayList<Route>       routes       = new ArrayList<>();
    static ArrayList<Reservation> reservations = new ArrayList<>();
    static Admin  admin;
    static Scanner sc = new Scanner(System.in);

    // Auto-incrementing counters for IDs
    static int resCounter = 1;
    static int payCounter = 1;

    public static void main(String[] args) {
        System.out.println("\n  Loading data from files...");
        loadAll();
        System.out.println("  Data loaded successfully.\n");
        mainMenu();
        saveAll();
        System.out.println("\n  Data saved. Goodbye!\n");
        sc.close();
    }

    static void loadAll() {
        admin        = FileHandler.loadAdmin();
        customers    = FileHandler.loadCustomers();
        routes       = FileHandler.loadRoutes();
        buses        = FileHandler.loadBuses();
        reservations = FileHandler.loadReservations();
        resCounter   = reservations.size() + 1;
    }

    static void saveAll() {
        FileHandler.saveUsers(customers, admin);
        FileHandler.saveRoutes(routes);
        FileHandler.saveBuses(buses);
        FileHandler.saveReservations(reservations);
    }

    static void mainMenu() {
        while (true) {
            System.out.println("  ==============================");
            System.out.println("      BUS RESERVATION SYSTEM  ");
            System.out.println("  ==============================");
            System.out.println("  1. Admin Login");
            System.out.println("  2. Customer");
            System.out.println("  3. Exit");
            System.out.print  ("  Choice: ");
            switch (sc.nextLine().trim()) {
                case "1": adminLogin();   break;
                case "2": customerMenu(); break;
                case "3": return;
                default : System.out.println("  Invalid choice.\n");
            }
        }
    }

    // ============================================================
    // ADMIN SECTION
    // ============================================================
    static void adminLogin() {
        System.out.print("\n  Admin Username: ");
        String u = sc.nextLine().trim();
        System.out.print("  Admin Password: ");
        String p = sc.nextLine().trim();
        if (admin.login(u, p)) {
            System.out.println("  Login successful!\n");
            adminPanel();
        } else {
            System.out.println("  Invalid credentials.\n");
        }
    }

    static void adminPanel() {
        while (true) {
            System.out.println("\n  ===== ADMIN PANEL =====");
            System.out.println("  1. Add Route");
            System.out.println("  2. Add Bus");
            System.out.println("  3. View All Routes");
            System.out.println("  4. View All Buses");
            System.out.println("  5. View All Customers");
            System.out.println("  6. View All Reservations");
            System.out.println("  7. Revenue Report");
            System.out.println("  8. Bus Ratings Report");
            System.out.println("  9. Logout");
            System.out.print  ("  Choice: ");
            switch (sc.nextLine().trim()) {
                case "1": adminAddRoute();                          break;
                case "2": adminAddBus();                            break;
                case "3": adminViewRoutes();                        break;
                case "4": adminViewBuses();                         break;
                case "5": admin.viewAllCustomers(customers);        break;
                case "6": admin.viewAllReservations(reservations);  break;
                case "7": admin.revenueReport(reservations);        break;
                case "8": admin.busRatingsReport(buses);            break;
                case "9": System.out.println("  Logged out.\n"); return;
                default : System.out.println("  Invalid choice.");
            }
        }
    }

    // Add a new route with boarding & dropping points
    static void adminAddRoute() {
        System.out.println("\n  --- Add Route ---");
        String routeId = "RT" + (routes.size() + 1);
        System.out.print("  Source city      : "); String src  = sc.nextLine().trim();
        System.out.print("  Destination city : "); String dest = sc.nextLine().trim();
        System.out.print("  Distance (km)    : ");
        double dist = parseDouble(sc.nextLine());
        System.out.print("  Base price (Rs.) : ");
        double price = parseDouble(sc.nextLine());

        Route route = new Route(routeId, src, dest, dist, price);

        // Collect boarding points
        System.out.println("  Enter boarding points (type 'done' to finish):");
        while (true) {
            System.out.print("    Add boarding point: ");
            String bp = sc.nextLine().trim();
            if ("done".equalsIgnoreCase(bp)) break;
            if (!bp.isEmpty()) route.addBoardingPoint(bp);
        }

        // Collect dropping points
        System.out.println("  Enter dropping points (type 'done' to finish):");
        while (true) {
            System.out.print("    Add dropping point: ");
            String dp = sc.nextLine().trim();
            if ("done".equalsIgnoreCase(dp)) break;
            if (!dp.isEmpty()) route.addDroppingPoint(dp);
        }

        routes.add(route);
        saveAll();
        System.out.println("  Route " + routeId + " added successfully.\n");
    }

    // Add a new bus assigned to an existing route
    static void adminAddBus() {
        System.out.println("\n  --- Add Bus ---");
        if (routes.isEmpty()) {
            System.out.println("  No routes available. Please add a route first.\n");
            return;
        }
        adminViewRoutes();
        System.out.print("  Route ID to assign bus: ");
        String routeId = sc.nextLine().trim();
        if (findRoute(routeId) == null) {
            System.out.println("  Route not found.\n"); return;
        }

        System.out.print("  Bus Number (e.g. TN01AB1234) : "); String busNo   = sc.nextLine().trim();
        System.out.print("  Bus Name                     : "); String busName = sc.nextLine().trim();
        System.out.print("  Departure time (e.g. 08:00AM): "); String dep     = sc.nextLine().trim();
        System.out.print("  Total seats                  : ");
        int seats = parseInt(sc.nextLine());

        Bus bus = new Bus(busNo, busName, routeId, dep, seats);

        System.out.println("  Add amenities (AC / WiFi / Charging / TV). Type 'done' to finish:");
        while (true) {
            System.out.print("    Amenity: ");
            String a = sc.nextLine().trim();
            if ("done".equalsIgnoreCase(a)) break;
            if (!a.isEmpty()) bus.addAmenity(a);
        }

        buses.add(bus);
        saveAll();
        System.out.println("  Bus " + busNo + " added successfully.\n");
    }

    static void adminViewRoutes() {
        System.out.println("\n  ===== All Routes (" + routes.size() + ") =====");
        if (routes.isEmpty()) { System.out.println("  No routes added yet.\n"); return; }
        for (Route r : routes) r.display();
    }

    static void adminViewBuses() {
        System.out.println("\n  ===== All Buses (" + buses.size() + ") =====");
        if (buses.isEmpty()) { System.out.println("  No buses added yet.\n"); return; }
        for (Bus b : buses) b.display();
    }

    // ============================================================
    // CUSTOMER SECTION
    // ============================================================
    static void customerMenu() {
        while (true) {
            System.out.println("\n  ===== CUSTOMER MENU =====");
            System.out.println("  1. Login");
            System.out.println("  2. Register");
            System.out.println("  3. Back");
            System.out.print  ("  Choice: ");
            switch (sc.nextLine().trim()) {
                case "1":
                    Customer c = customerLogin();
                    if (c != null) customerPanel(c);
                    break;
                case "2": customerRegister(); break;
                case "3": return;
                default : System.out.println("  Invalid choice.");
            }
        }
    }

    static Customer customerLogin() {
        System.out.print("\n  Username: "); String u = sc.nextLine().trim();
        System.out.print("  Password: "); String p = sc.nextLine().trim();
        for (Customer c : customers) {
            if (c.login(u, p)) {
                System.out.println("  Welcome, " + c.getName() + "!\n");
                return c;
            }
        }
        System.out.println("  Invalid credentials.\n");
        return null;
    }

    static void customerRegister() {
        System.out.println("\n  --- Register ---");
        System.out.print("  Choose username : "); String u = sc.nextLine().trim();
        // Check for duplicate username
        for (Customer c : customers) {
            if (c.getUsername().equalsIgnoreCase(u)) {
                System.out.println("  Username already taken.\n"); return;
            }
        }
        System.out.print("  Password        : "); String pw    = sc.nextLine().trim();
        System.out.print("  Full Name       : "); String name  = sc.nextLine().trim();
        System.out.print("  Phone           : "); String phone = sc.nextLine().trim();
        System.out.print("  Email           : "); String email = sc.nextLine().trim();

        Customer c = new Customer(u, pw, name, phone, email);
        customers.add(c);
        saveAll();
        System.out.println("  Registration successful! You can now login.\n");
    }

    static void customerPanel(Customer customer) {
        while (true) {
            System.out.println("\n  ===== CUSTOMER PANEL =====");
            System.out.println("  1. Search & Book Ticket");
            System.out.println("  2. Cancel Ticket");
            System.out.println("  3. View Booking History");
            System.out.println("  4. Rate a Bus");
            System.out.println("  5. My Profile");
            System.out.println("  6. Logout");
            System.out.print  ("  Choice: ");
            switch (sc.nextLine().trim()) {
                case "1": searchAndBook(customer);        break;
                case "2": cancelTicket(customer);         break;
                case "3": viewBookingHistory(customer);   break;
                case "4": rateBus(customer);              break;
                case "5": customer.showProfile();         break;
                case "6": System.out.println("  Logged out.\n"); return;
                default : System.out.println("  Invalid choice.");
            }
        }
    }

    // ============================================================
    // BOOKING FLOW
    // ============================================================
    static void searchAndBook(Customer customer) {
        System.out.println("\n  --- Search Buses ---");
        System.out.print("  From (source)      : "); String src  = sc.nextLine().trim();
        System.out.print("  To   (destination) : "); String dest = sc.nextLine().trim();

        // Find buses on matching routes
        ArrayList<Bus> matched = new ArrayList<>();
        for (Bus b : buses) {
            Route r = findRoute(b.getRouteId());
            if (r != null
                && r.getSource().equalsIgnoreCase(src)
                && r.getDestination().equalsIgnoreCase(dest)) {
                matched.add(b);
            }
        }

        if (matched.isEmpty()) {
            System.out.println("  No buses found for " + src + " -> " + dest + "\n");
            return;
        }

        // Display matching buses
        System.out.println("\n  Available Buses:");
        for (int i = 0; i < matched.size(); i++) {
            System.out.println("  [" + (i + 1) + "]");
            matched.get(i).display();
        }

        System.out.print("  Select bus (number): ");
        int idx = parseInt(sc.nextLine()) - 1;
        if (idx < 0 || idx >= matched.size()) {
            System.out.println("  Invalid selection.\n"); return;
        }

        Bus   selectedBus   = matched.get(idx);
        Route selectedRoute = findRoute(selectedBus.getRouteId());

        // Handle full bus - offer waitlist
        if (selectedBus.availableSeats() == 0) {
            System.out.println("  This bus is fully booked!");
            System.out.print  ("  Join waitlist? (yes/no): ");
            if ("yes".equalsIgnoreCase(sc.nextLine().trim())) {
                selectedBus.addToWaitlist(customer.getUsername());
                saveAll();
            }
            return;
        }

        // ---- Boarding point selection ----
        ArrayList<String> bps = selectedRoute.getBoardingPoints();
        if (bps.isEmpty()) {
            System.out.println("  No boarding points defined for this route.");
            return;
        }
        System.out.println("\n  Boarding Points:");
        for (int i = 0; i < bps.size(); i++)
            System.out.println("    " + (i + 1) + ". " + bps.get(i));
        System.out.print("  Select boarding point: ");
        int bpIdx = parseInt(sc.nextLine()) - 1;
        if (bpIdx < 0 || bpIdx >= bps.size()) {
            System.out.println("  Invalid boarding point.\n"); return;
        }
        String chosenBoarding = bps.get(bpIdx);

        // ---- Dropping point selection ----
        ArrayList<String> dps = selectedRoute.getDroppingPoints();
        if (dps.isEmpty()) {
            System.out.println("  No dropping points defined for this route.");
            return;
        }
        System.out.println("\n  Dropping Points:");
        for (int i = 0; i < dps.size(); i++)
            System.out.println("    " + (i + 1) + ". " + dps.get(i));
        System.out.print("  Select dropping point: ");
        int dpIdx = parseInt(sc.nextLine()) - 1;
        if (dpIdx < 0 || dpIdx >= dps.size()) {
            System.out.println("  Invalid dropping point.\n"); return;
        }
        String chosenDropping = dps.get(dpIdx);

        // ---- Seat layout ----
        selectedBus.displaySeatLayout();

        // ---- Travel date ----
        System.out.print("  Travel Date (DD-MM-YYYY): ");
        String travelDate = sc.nextLine().trim();

        // ---- Add passengers ----
        System.out.print("  Number of passengers    : ");
        int numPax = parseInt(sc.nextLine());
        if (numPax <= 0 || numPax > selectedBus.availableSeats()) {
            System.out.println("  Invalid number or not enough seats available.\n");
            return;
        }

        ArrayList<Passenger> paxList  = new ArrayList<>();
        ArrayList<Double>    fareList = new ArrayList<>();
        double totalFare = 0;

        for (int i = 0; i < numPax; i++) {
            System.out.println("\n  Passenger " + (i + 1) + ":");
            System.out.print  ("    Name        : "); String pName = sc.nextLine().trim();
            System.out.print  ("    Age         : "); int pAge = parseInt(sc.nextLine());
            System.out.print  ("    Seat Number (e.g. S1): "); String seatNo = sc.nextLine().trim().toUpperCase();

            Seat seat = selectedBus.getSeatMap().get(seatNo);
            if (seat == null) {
                System.out.println("    Seat " + seatNo + " does not exist. Skipping.");
                continue;
            }
            if (seat.isBooked()) {
                System.out.println("    Seat " + seatNo + " is already booked. Skipping.");
                continue;
            }

            Passenger pax  = new Passenger(pName, pAge, seatNo);
            double seatPrc = seat.getPrice(selectedRoute.getBasePrice());
            double fare    = pax.calculateFare(seatPrc);

            System.out.printf("    Type: %-6s | Fare: Rs.%.2f%n", pax.getType(), fare);
            paxList.add(pax);
            fareList.add(fare);
            totalFare += fare;
        }

        if (paxList.isEmpty()) {
            System.out.println("  No valid passengers added. Booking cancelled.\n");
            return;
        }

        System.out.printf("%n  Total Fare: Rs.%.2f%n", totalFare);

        // ---- Payment ----
        String payId = "PAY" + (payCounter++);
        Payment payment = new Payment(payId, "R" + resCounter, totalFare);
        if (!payment.processPayment(sc)) {
            System.out.println("  Booking cancelled due to failed payment.\n");
            payCounter--; // rollback counter
            return;
        }

        // ---- Create reservation ----
        String resId = "RES" + (resCounter++);
        Reservation res = new Reservation(
            resId, customer.getUsername(), selectedBus.getBusNumber(),
            selectedRoute.getRouteId(), travelDate, chosenBoarding, chosenDropping);

        for (int i = 0; i < paxList.size(); i++) {
            res.addPassenger(paxList.get(i), fareList.get(i));
            selectedBus.bookSeat(paxList.get(i).getSeatNumber());
        }

        reservations.add(res);
        customer.addBooking(resId);
        saveAll();

        // ---- Print bill ----
        new Bill(res, payment, selectedBus, selectedRoute).print();
    }

    // ============================================================
    // CANCEL TICKET
    // ============================================================
    static void cancelTicket(Customer customer) {
        System.out.println("\n  --- Cancel Ticket ---");
        if (customer.getBookingHistory().isEmpty()) {
            System.out.println("  You have no bookings.\n"); return;
        }

        System.out.println("  Your confirmed reservations:");
        boolean any = false;
        for (String rid : customer.getBookingHistory()) {
            Reservation r = findReservation(rid);
            if (r != null && "CONFIRMED".equals(r.getStatus())) {
                r.displaySummary();
                any = true;
            }
        }
        if (!any) { System.out.println("  No confirmed bookings found.\n"); return; }

        System.out.print("  Enter Reservation ID to cancel: ");
        String rid = sc.nextLine().trim();
        Reservation res = findReservation(rid);

        if (res == null || !res.getCustomerUsername().equals(customer.getUsername())) {
            System.out.println("  Reservation not found.\n"); return;
        }
        if ("CANCELLED".equals(res.getStatus())) {
            System.out.println("  Already cancelled.\n"); return;
        }

        // Release seats on the bus
        Bus bus = findBus(res.getBusNumber());
        if (bus != null) {
            for (Passenger p : res.getPassengers()) bus.cancelSeat(p.getSeatNumber());
            // Notify next customer on waitlist
            String nextInLine = bus.pollWaitlist();
            if (nextInLine != null)
                System.out.println("  Seat released. Notifying waitlisted customer: " + nextInLine);
        }

        res.setStatus("CANCELLED");
        customer.removeBooking(rid);
        saveAll();
        System.out.println("  Reservation " + rid + " cancelled. Refund will be processed.\n");
    }

    // ============================================================
    // VIEW BOOKING HISTORY
    // ============================================================
    static void viewBookingHistory(Customer customer) {
        System.out.println("\n  --- Booking History ---");
        if (customer.getBookingHistory().isEmpty()) {
            System.out.println("  No bookings yet.\n"); return;
        }
        for (String rid : customer.getBookingHistory()) {
            Reservation r = findReservation(rid);
            if (r != null) r.displayDetailed();
        }
    }

    // ============================================================
    // RATE A BUS
    // ============================================================
    static void rateBus(Customer customer) {
        System.out.println("\n  --- Rate a Bus ---");
        // Show buses the customer has travelled on
        boolean hasTravelled = false;
        for (String rid : customer.getBookingHistory()) {
            Reservation r = findReservation(rid);
            if (r != null && "CONFIRMED".equals(r.getStatus())) {
                System.out.println("  Bus: " + r.getBusNumber()
                    + "  | Reservation: " + rid
                    + "  | Date: " + r.getTravelDate());
                hasTravelled = true;
            }
        }
        if (!hasTravelled) {
            System.out.println("  No confirmed trips to rate.\n"); return;
        }

        System.out.print("  Enter Bus Number to rate: ");
        String busNo = sc.nextLine().trim();
        Bus bus = findBus(busNo);
        if (bus == null) { System.out.println("  Bus not found.\n"); return; }

        System.out.print("  Your rating (1-5): ");
        int rating = parseInt(sc.nextLine());
        if (rating < 1 || rating > 5) { System.out.println("  Invalid rating.\n"); return; }

        System.out.print("  Comment (optional, press Enter to skip): ");
        String comment = sc.nextLine().trim();
        if (comment.isEmpty()) comment = "No comment";

        bus.addRating(rating);
        FileHandler.appendReview(customer.getUsername(), busNo, rating, comment);
        saveAll();
        System.out.println("  Thank you for your feedback!\n");
    }

    // ============================================================
    // HELPER FINDERS
    // ============================================================
    static Route findRoute(String routeId) {
        for (Route r : routes) if (r.getRouteId().equals(routeId)) return r;
        return null;
    }

    static Bus findBus(String busNumber) {
        for (Bus b : buses) if (b.getBusNumber().equals(busNumber)) return b;
        return null;
    }

    static Reservation findReservation(String resId) {
        for (Reservation r : reservations) if (r.getReservationId().equals(resId)) return r;
        return null;
    }

    // Safe int / double parsers
    static int parseInt(String s) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return 0; }
    }
    static double parseDouble(String s) {
        try { return Double.parseDouble(s.trim()); } catch (Exception e) { return 0.0; }
    }
}
