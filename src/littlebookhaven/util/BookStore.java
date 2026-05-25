package littlebookhaven.util;

import littlebookhaven.model.*;
import java.util.ArrayList;
import java.util.List;

/**
 * BookStore is the central service class that manages books and users.
 * Demonstrates: Encapsulation, Collections, Business Logic
 */
public class BookStore {

    private List<Book> books;
    private List<User> users;
    private User loggedInUser;

    public BookStore() {
        books = FileManager.loadBooks();
        users = FileManager.loadUsers();
        loggedInUser = null;
    }

    // ======================== AUTH ========================

    public User login(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username) && user.verifyPassword(password)) {
                loggedInUser = user;
                return user;
            }
        }
        return null;
    }

    public void logout() {
        loggedInUser = null;
    }

    public User getLoggedInUser() {
        return loggedInUser;
    }

    // ======================== BOOK OPERATIONS ========================

    public void addBook(Book book) {
        books.add(book);
        FileManager.saveBooks(books);
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    public List<Book> searchByGenre(Genre genre) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getGenre() == genre) {
                result.add(book);
            }
        }
        return result;
    }

    public List<Book> searchByTitle(String keyword) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(book);
            }
        }
        return result;
    }

    public List<Book> searchByAuthor(String keyword) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(book);
            }
        }
        return result;
    }

    public boolean deleteBook(int bookId) {
        return books.removeIf(b -> b.getBookId() == bookId);
    }

    public void saveBooks() {
        FileManager.saveBooks(books);
    }

    // ======================== USER OPERATIONS (Manager only) ========================

    public boolean createCashier(String username, String password, String fullName) {
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(username)) return false; // duplicate
        }
        Cashier newCashier = new Cashier(username, password, fullName);
        users.add(newCashier);
        FileManager.saveUsers(users);
        return true;
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    public boolean isManager() {
        return loggedInUser instanceof Manager;
    }
}
