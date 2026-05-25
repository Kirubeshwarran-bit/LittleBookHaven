package littlebookhaven;

import littlebookhaven.ui.LoginFrame;
import littlebookhaven.util.BookStore;

import javax.swing.*;

/**
 * Main entry point for The Little Book Haven application.
 * Module: CSE4006 – Object Oriented Programming
 */
public class Main {

    public static void main(String[] args) {
        // Set system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            // fallback to default
        }

        // Launch on Event Dispatch Thread (Swing best practice)
        SwingUtilities.invokeLater(() -> {
            BookStore store = new BookStore();
            LoginFrame loginFrame = new LoginFrame(store);
            loginFrame.setVisible(true);
        });
    }
}
