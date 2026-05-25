package littlebookhaven.util;

import littlebookhaven.model.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * FileManager handles all file I/O operations for The Little Book Haven.
 * Demonstrates: File Handling (Read/Write), Utility class
 */
public class FileManager {

    private static final String BOOKS_FILE = "data/books.csv";
    private static final String USERS_FILE = "data/users.csv";

    // ===================== BOOK FILE OPERATIONS =====================

    public static void saveBooks(List<Book> books) {
        try {
            File dir = new File("data");
            if (!dir.exists()) dir.mkdirs();

            BufferedWriter writer = new BufferedWriter(new FileWriter(BOOKS_FILE));
            for (Book book : books) {
                writer.write(book.toCSV());
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            System.err.println("[ERROR] Failed to save books: " + e.getMessage());
        }
    }

    public static List<Book> loadBooks() {
        List<Book> books = new ArrayList<>();
        File file = new File(BOOKS_FILE);
        if (!file.exists()) return books;

        try {
            BufferedReader reader = new BufferedReader(new FileReader(BOOKS_FILE));
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",", 7);
                if (parts.length < 7) continue;

                int id = Integer.parseInt(parts[0].trim());
                String title = parts[1].trim();
                String author = parts[2].trim();
                Genre genre = Genre.fromDisplayName(parts[3].trim());
                double price = Double.parseDouble(parts[4].trim());
                int qty = Integer.parseInt(parts[5].trim());
                String isbn = parts[6].trim();

                books.add(new Book(id, title, author, genre, price, qty, isbn));
            }
            reader.close();
        } catch (IOException | NumberFormatException e) {
            System.err.println("[ERROR] Failed to load books: " + e.getMessage());
        }
        return books;
    }

    // ===================== USER FILE OPERATIONS =====================

    public static void saveUsers(List<User> users) {
        try {
            File dir = new File("data");
            if (!dir.exists()) dir.mkdirs();

            BufferedWriter writer = new BufferedWriter(new FileWriter(USERS_FILE));
            for (User user : users) {
                writer.write(user.toCSV());
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            System.err.println("[ERROR] Failed to save users: " + e.getMessage());
        }
    }

    public static List<User> loadUsers() {
        List<User> users = new ArrayList<>();
        File file = new File(USERS_FILE);

        if (!file.exists()) {
            // Create default manager and cashier if no file exists
            users.add(new Manager("admin", "admin123", "System Manager"));
            users.add(new Cashier("cashier1", "cash123", "Default Cashier"));
            saveUsers(users);
            return users;
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(USERS_FILE));
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",", 4);
                if (parts.length < 4) continue;

                String username = parts[0].trim();
                String password = parts[1].trim();
                String fullName = parts[2].trim();
                String role = parts[3].trim();

                if (role.equalsIgnoreCase("MANAGER")) {
                    users.add(new Manager(username, password, fullName));
                } else {
                    users.add(new Cashier(username, password, fullName));
                }
            }
            reader.close();
        } catch (IOException e) {
            System.err.println("[ERROR] Failed to load users: " + e.getMessage());
        }
        return users;
    }
}
