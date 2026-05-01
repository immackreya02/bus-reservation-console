// ============================================================
// Passenger.java
// Represents one traveller on a reservation.
// Calculates fare based on age type and seat price.
// ============================================================
public class Passenger {

    private String name;
    private int    age;
    private String type;       // "adult", "child", "infant"
    private String seatNumber;

    public Passenger(String name, int age, String seatNumber) {
        this.name       = name;
        this.age        = age;
        this.seatNumber = seatNumber;
        this.type       = resolveType(age);
    }

    // Determine passenger type from age
    // infant: 0-1  |  child: 2-11  |  adult: 12+
    private String resolveType(int age) {
        if (age < 2)  return "infant";
        if (age < 12) return "child";
        return "adult";
    }

    // ---- Getters ----
    public String getName()       { return name; }
    public int    getAge()        { return age; }
    public String getType()       { return type; }
    public String getSeatNumber() { return seatNumber; }

    // Fare rules:  adult=full  |  child=50%  |  infant=free
    public double calculateFare(double seatPrice) {
        switch (type) {
            case "infant": return 0.0;
            case "child":  return seatPrice * 0.50;
            default:       return seatPrice;
        }
    }

    // Print one passenger row in a bill
    public void printBillRow(double fare) {
        System.out.printf("  %-20s | Age: %2d | %-6s | Seat: %-4s | Rs. %.2f%n",
            name, age, type, seatNumber, fare);
    }

    // CSV: name,age,type,seatNumber
    public String toCSV() {
        return name + "," + age + "," + type + "," + seatNumber;
    }
}
