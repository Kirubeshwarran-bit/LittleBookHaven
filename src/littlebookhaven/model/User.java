package littlebookhaven.model;

/**
 * Abstract base class representing a User in The Little Book Haven system.
 * Demonstrates: Abstraction, Encapsulation
 */
public abstract class User {

    // Encapsulation: private fields
    private String username;
    private String password;
    private String fullName;
    private String role;

    // Constructor
    public User(String username, String password, String fullName, String role) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.role = role;
    }

    // Abstract method - Polymorphism via method overriding
    public abstract String getPermissions();

    // Getters and Setters (Encapsulation)
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    // Method to verify password
    public boolean verifyPassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }

    // Convert to CSV for file storage
    public String toCSV() {
        return username + "," + password + "," + fullName + "," + role;
    }

    @Override
    public String toString() {
        return "Username: " + username + " | Name: " + fullName + " | Role: " + role;
    }
}
