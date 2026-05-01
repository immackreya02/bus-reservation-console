// ============================================================
// Payment.java
// Handles payment selection and simulates processing.
// ============================================================
import java.util.Scanner;

public class Payment {

    private String paymentId;
    private String reservationId;
    private double amount;
    private String method;    // "cash", "card", or "upi"
    private boolean success;

    public Payment(String paymentId, String reservationId, double amount) {
        this.paymentId     = paymentId;
        this.reservationId = reservationId;
        this.amount        = amount;
        this.success       = false;
    }

    // ---- Getters ----
    public String  getPaymentId() { return paymentId; }
    public String  getMethod()    { return method; }
    public double  getAmount()    { return amount; }
    public boolean isSuccess()    { return success; }

    // Prompt user to pick a payment method and simulate processing
    public boolean processPayment(Scanner sc) {
        System.out.println("\n  ===== Payment Gateway =====");
        System.out.printf ("  Amount Due : Rs. %.2f%n", amount);
        System.out.println("  Select Payment Method:");
        System.out.println("    1. Cash");
        System.out.println("    2. Card");
        System.out.println("    3. UPI");
        System.out.print  ("  Choice: ");

        String input = sc.nextLine().trim();
        switch (input) {
            case "1": method = "Cash"; break;
            case "2": method = "Card"; break;
            case "3": method = "UPI";  break;
            default:
                System.out.println("  Invalid choice. Payment cancelled.");
                return false;
        }

        // Simulate gateway
        System.out.println("  Processing " + method + " payment...");
        System.out.println("  Payment Successful!  ID: " + paymentId);
        success = true;
        return true;
    }
}
