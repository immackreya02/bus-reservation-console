// ============================================================
// Bill.java
// Generates and prints the final booking receipt.
// ============================================================
public class Bill {

    private Reservation reservation;
    private Payment     payment;
    private Bus         bus;
    private Route       route;

    public Bill(Reservation reservation, Payment payment, Bus bus, Route route) {
        this.reservation = reservation;
        this.payment     = payment;
        this.bus         = bus;
        this.route       = route;
    }

    public void print() {
        System.out.println();
        System.out.println("  **************************************************");
        System.out.println("  *         BUS RESERVATION SYSTEM - BILL          *");
        System.out.println("  **************************************************");
        System.out.println("  Reservation ID : " + reservation.getReservationId());
        System.out.println("  Payment ID     : " + payment.getPaymentId());
        System.out.println("  Customer       : " + reservation.getCustomerUsername());
        System.out.println("  --------------------------------------------------");
        System.out.println("  Bus            : " + bus.getBusName()
                                                + " (" + bus.getBusNumber() + ")");
        System.out.println("  Route          : " + route.getSource()
                                                + "  -->  " + route.getDestination());
        System.out.println("  Departure      : " + bus.getDepartureTime());
        System.out.println("  Travel Date    : " + reservation.getTravelDate());
        System.out.println("  Boarding Point : " + reservation.getBoardingPoint());
        System.out.println("  Dropping Point : " + reservation.getDroppingPoint());
        System.out.println("  --------------------------------------------------");
        System.out.println("  Passengers:");
        System.out.println("  " + "-".repeat(70));

        double computedTotal = 0;
        for (Passenger p : reservation.getPassengers()) {
            Seat seat      = bus.getSeatMap().get(p.getSeatNumber());
            double sPrc    = (seat != null) ? seat.getPrice(route.getBasePrice())
                                            : route.getBasePrice();
            double fare    = p.calculateFare(sPrc);
            p.printBillRow(fare);
            computedTotal += fare;
        }

        System.out.println("  " + "-".repeat(70));
        System.out.printf ("  Total Fare     : Rs. %.2f%n", computedTotal);
        System.out.println("  Payment Method : " + payment.getMethod());
        System.out.println("  Payment Status : PAID");
        System.out.println("  **************************************************");
        System.out.println("       Thank you for travelling with us!");
        System.out.println("  **************************************************");
        System.out.println();
    }
}
