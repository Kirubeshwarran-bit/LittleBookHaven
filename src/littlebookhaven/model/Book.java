package littlebookhaven.model;

/**
 * Book class representing a book in The Little Book Haven.
 * Demonstrates: Encapsulation (private fields + getters/setters)
 */
public class Book {

    private static int idCounter = 1;

    // Encapsulated fields
    private int bookId;
    private String title;
    private String author;
    private Genre genre;
    private double price;
    private int quantity;
    private String isbn;

    // Parameterized constructor
    public Book(String title, String author, Genre genre, double price, int quantity, String isbn) {
        this.bookId = idCounter++;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.price = price;
        this.quantity = quantity;
        this.isbn = isbn;
    }

    // Constructor for loading from file (with existing ID)
    public Book(int bookId, String title, String author, Genre genre, double price, int quantity, String isbn) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.price = price;
        this.quantity = quantity;
        this.isbn = isbn;
        if (bookId >= idCounter) {
            idCounter = bookId + 1;
        }
    }

    // Getters & Setters (Encapsulation)
    public int getBookId() { return bookId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public Genre getGenre() { return genre; }
    public void setGenre(Genre genre) { this.genre = genre; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    // Convert to CSV for file storage
    public String toCSV() {
        return bookId + "," + title + "," + author + "," + genre.name() + "," + price + "," + quantity + "," + isbn;
    }

    // Static method to reset counter (used when loading from file)
    public static void setIdCounter(int value) {
        idCounter = value;
    }

    @Override
    public String toString() {
        return String.format("[ID:%d] %-30s | %-20s | %-20s | LKR %.2f | Qty: %d | ISBN: %s",
                bookId, title, author, genre.getDisplayName(), price, quantity, isbn);
    }
}
