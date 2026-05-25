package littlebookhaven.model;

/**
 * Cashier class - inherits from User.
 * Demonstrates: Inheritance, Polymorphism (method overriding)
 */
public class Cashier extends User {

    // Constructor
    public Cashier(String username, String password, String fullName) {
        super(username, password, fullName, "CASHIER");
    }

    // Polymorphism: Overriding abstract method
    @Override
    public String getPermissions() {
        return "View Books | Add Books | Search Books by Category";
    }

    @Override
    public String toString() {
        return "[CASHIER] " + super.toString();
    }
}
