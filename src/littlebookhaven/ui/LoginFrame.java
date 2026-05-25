package littlebookhaven.ui;

import littlebookhaven.model.User;
import littlebookhaven.util.BookStore;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

/**
 * LoginFrame: The entry point UI for The Little Book Haven system.
 */
public class LoginFrame extends JFrame {

    private BookStore store;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JLabel lblStatus;

    // Color palette
    private static final Color BG_DARK    = new Color(28, 28, 35);
    private static final Color CARD_BG    = new Color(40, 40, 52);
    private static final Color ACCENT     = new Color(212, 163, 89);   // warm gold
    private static final Color ACCENT2    = new Color(180, 120, 60);
    private static final Color TEXT_LIGHT = new Color(235, 230, 215);
    private static final Color TEXT_MUTED = new Color(150, 145, 135);
    private static final Color FIELD_BG   = new Color(55, 55, 68);
    private static final Color ERROR_RED  = new Color(220, 80, 70);

    public LoginFrame(BookStore store) {
        this.store = store;
        initUI();
    }

    private void initUI() {
        setTitle("The Little Book Haven — Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(480, 580);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BG_DARK);
        setContentPane(root);

        // ---- TOP BANNER ----
        JPanel banner = new JPanel();
        banner.setBackground(BG_DARK);
        banner.setLayout(new BoxLayout(banner, BoxLayout.Y_AXIS));
        banner.setBorder(new EmptyBorder(40, 30, 20, 30));

        JLabel lblIcon = new JLabel("📚", SwingConstants.CENTER);
        lblIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 56));
        lblIcon.setAlignmentX(CENTER_ALIGNMENT);

        JLabel lblTitle = new JLabel("The Little Book Haven");
        lblTitle.setFont(new Font("Georgia", Font.BOLD, 22));
        lblTitle.setForeground(ACCENT);
        lblTitle.setAlignmentX(CENTER_ALIGNMENT);

        JLabel lblSub = new JLabel("Bookstore Management System");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSub.setForeground(TEXT_MUTED);
        lblSub.setAlignmentX(CENTER_ALIGNMENT);

        banner.add(lblIcon);
        banner.add(Box.createVerticalStrut(10));
        banner.add(lblTitle);
        banner.add(Box.createVerticalStrut(6));
        banner.add(lblSub);

        // ---- CARD PANEL ----
        JPanel card = new JPanel();
        card.setBackground(CARD_BG);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(30, 40, 30, 40));

        JLabel lblLogin = new JLabel("Sign In");
        lblLogin.setFont(new Font("Georgia", Font.BOLD, 18));
        lblLogin.setForeground(TEXT_LIGHT);
        lblLogin.setAlignmentX(LEFT_ALIGNMENT);

        // Username
        JLabel lblUser = makeLabel("Username");
        txtUsername = makeTextField();

        // Password
        JLabel lblPass = makeLabel("Password");
        txtPassword = new JPasswordField();
        stylePasswordField(txtPassword);

        // Status
        lblStatus = new JLabel(" ");
        lblStatus.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblStatus.setForeground(ERROR_RED);
        lblStatus.setAlignmentX(LEFT_ALIGNMENT);

        // Login button
        btnLogin = new JButton("Login");
        styleButton(btnLogin, ACCENT, ACCENT2);
        btnLogin.setAlignmentX(LEFT_ALIGNMENT);
        btnLogin.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        btnLogin.addActionListener(e -> doLogin());

        // Enter key support
        txtPassword.addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) doLogin();
            }
        });
        txtUsername.addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) txtPassword.requestFocus();
            }
        });

        // Hint label
        JLabel lblHint = new JLabel("Default: admin / admin123");
        lblHint.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblHint.setForeground(TEXT_MUTED);
        lblHint.setAlignmentX(LEFT_ALIGNMENT);

        card.add(lblLogin);
        card.add(Box.createVerticalStrut(20));
        card.add(lblUser);
        card.add(Box.createVerticalStrut(6));
        card.add(txtUsername);
        card.add(Box.createVerticalStrut(16));
        card.add(lblPass);
        card.add(Box.createVerticalStrut(6));
        card.add(txtPassword);
        card.add(Box.createVerticalStrut(10));
        card.add(lblStatus);
        card.add(Box.createVerticalStrut(10));
        card.add(btnLogin);
        card.add(Box.createVerticalStrut(16));
        card.add(lblHint);

        // ---- FOOTER ----
        JPanel footer = new JPanel();
        footer.setBackground(BG_DARK);
        JLabel lblFooter = new JLabel("© 2025 The Little Book Haven");
        lblFooter.setForeground(TEXT_MUTED);
        lblFooter.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        footer.add(lblFooter);

        root.add(banner, BorderLayout.NORTH);
        root.add(card, BorderLayout.CENTER);
        root.add(footer, BorderLayout.SOUTH);
    }

    private void doLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            lblStatus.setText("Please enter username and password.");
            return;
        }

        User user = store.login(username, password);
        if (user != null) {
            lblStatus.setForeground(new Color(80, 200, 120));
            lblStatus.setText("Login successful! Welcome, " + user.getFullName());
            SwingUtilities.invokeLater(() -> {
                new DashboardFrame(store).setVisible(true);
                dispose();
            });
        } else {
            lblStatus.setForeground(ERROR_RED);
            lblStatus.setText("Invalid username or password.");
            txtPassword.setText("");
        }
    }

    // ---- UI Helpers ----
    private JLabel makeLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setForeground(TEXT_MUTED);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lbl.setAlignmentX(LEFT_ALIGNMENT);
        return lbl;
    }

    private JTextField makeTextField() {
        JTextField tf = new JTextField();
        tf.setBackground(FIELD_BG);
        tf.setForeground(TEXT_LIGHT);
        tf.setCaretColor(ACCENT);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(80, 80, 100), 1),
                new EmptyBorder(8, 12, 8, 12)));
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        tf.setAlignmentX(LEFT_ALIGNMENT);
        return tf;
    }

    private void stylePasswordField(JPasswordField pf) {
        pf.setBackground(FIELD_BG);
        pf.setForeground(TEXT_LIGHT);
        pf.setCaretColor(ACCENT);
        pf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(80, 80, 100), 1),
                new EmptyBorder(8, 12, 8, 12)));
        pf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        pf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        pf.setAlignmentX(LEFT_ALIGNMENT);
    }

    private void styleButton(JButton btn, Color bg, Color hover) {
        btn.setBackground(bg);
        btn.setForeground(BG_DARK);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(hover); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(bg); }
        });
    }
}
