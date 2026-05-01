// ============================================================
// User.java
// Base class for Admin and Customer.
// Holds common fields: username, password, role.
// ============================================================
public class User {

    protected String username;
    protected String password;
    protected String role; // "admin" or "customer"

    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role     = role;
    }

    // Validate credentials
    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    // Getters
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole()     { return role; }

    // CSV: username,password,role
    public String toCSV() {
        return username + "," + password + "," + role;
    }
}
