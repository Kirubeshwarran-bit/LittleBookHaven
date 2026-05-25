package littlebookhaven.model;

/**
 * Manager class - inherits from Cashier (multilevel inheritance).
 * Demonstrates: Inheritance (multilevel), Polymorphism
 */
public class Manager extends Cashier {

    // Constructor
    public Manager(String username, String password, String fullName) {
        super(username, password, fullName);
        setRole("MANAGER");
    }

    // Polymorphism: Overriding getPermissions() again
    @Override
    public String getPermissions() {
        return super.getPermissions() + " | Create Cashier Accounts";
    }

    @Override
    public String toString() {
        return "[MANAGER] Username: " + getUsername() + " | Name: " + getFullName() + " | Role: " + getRole();
    }
}
