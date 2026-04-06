import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private DataStore      dataStore;
    private JTextField     usernameField;
    private JPasswordField passwordField;
    private JLabel         messageLabel;

    // Brand green color used throughout the app
    static final Color GREEN       = new Color(0x2E7D32);
    static final Color GREEN_DARK  = new Color(0x1B5E20);
    static final Color GREEN_LIGHT = new Color(0xE8F5E9);
    static final Color GRAY_LINE   = new Color(0xDDDDDD);
    static final Font  FONT_TITLE  = new Font("Arial", Font.BOLD, 22);
    static final Font  FONT_LABEL  = new Font("Arial", Font.BOLD, 12);
    static final Font  FONT_BODY   = new Font("Arial", Font.PLAIN, 13);

    public LoginFrame(DataStore dataStore) {
        this.dataStore = dataStore;
        setTitle("PawfectCare - Login");
        setSize(620, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        buildUI();
    }

    private void buildUI() {
        // Two-panel layout: green left side + white form right side
        JPanel root = new JPanel(new GridLayout(1, 2));

        // ---- Left panel: branding ----
        JPanel left = new JPanel();
        left.setBackground(GREEN);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBorder(BorderFactory.createEmptyBorder(50, 30, 50, 30));

        JLabel brand = new JLabel("PawfectCare");
        brand.setFont(new Font("Arial", Font.BOLD, 26));
        brand.setForeground(Color.WHITE);
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel tagline = new JLabel("Pet Care Management");
        tagline.setFont(new Font("Arial", Font.PLAIN, 14));
        tagline.setForeground(new Color(0xA5D6A7));
        tagline.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel tagline2 = new JLabel("System");
        tagline2.setFont(new Font("Arial", Font.PLAIN, 14));
        tagline2.setForeground(new Color(0xA5D6A7));
        tagline2.setAlignmentX(Component.LEFT_ALIGNMENT);

        left.add(brand);
        left.add(Box.createVerticalStrut(8));
        left.add(tagline);
        left.add(tagline2);
        left.add(Box.createVerticalGlue());

        JLabel hint = new JLabel("Demo logins:");
        hint.setFont(new Font("Arial", Font.BOLD, 11));
        hint.setForeground(new Color(0xC8E6C9));
        hint.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel hint2 = new JLabel("admin / admin123");
        hint2.setFont(new Font("Arial", Font.PLAIN, 11));
        hint2.setForeground(new Color(0xC8E6C9));
        hint2.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel hint3 = new JLabel("chriselle / pass123");
        hint3.setFont(new Font("Arial", Font.PLAIN, 11));
        hint3.setForeground(new Color(0xC8E6C9));
        hint3.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel hint4 = new JLabel("markh / pass123");
        hint4.setFont(new Font("Arial", Font.PLAIN, 11));
        hint4.setForeground(new Color(0xC8E6C9));
        hint4.setAlignmentX(Component.LEFT_ALIGNMENT);

        left.add(hint);
        left.add(Box.createVerticalStrut(3));
        left.add(hint2);
        left.add(hint3);
        left.add(hint4);

        // ---- Right panel: login form ----
        JPanel right = new JPanel(new GridBagLayout());
        right.setBackground(Color.WHITE);
        right.setBorder(BorderFactory.createEmptyBorder(30, 35, 30, 35));
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(5, 0, 5, 0);
        g.gridx = 0;

        JLabel title = new JLabel("Sign In");
        title.setFont(FONT_TITLE);
        title.setForeground(GREEN_DARK);
        g.gridy = 0; g.insets = new Insets(0, 0, 20, 0);
        right.add(title, g);

        g.insets = new Insets(4, 0, 2, 0);
        JLabel uLbl = new JLabel("USERNAME");
        uLbl.setFont(FONT_LABEL);
        uLbl.setForeground(Color.GRAY);
        g.gridy = 1; right.add(uLbl, g);

        usernameField = styledField();
        g.gridy = 2; g.insets = new Insets(0, 0, 10, 0);
        right.add(usernameField, g);

        g.insets = new Insets(4, 0, 2, 0);
        JLabel pLbl = new JLabel("PASSWORD");
        pLbl.setFont(FONT_LABEL);
        pLbl.setForeground(Color.GRAY);
        g.gridy = 3; right.add(pLbl, g);

        passwordField = styledPass();
        g.gridy = 4; g.insets = new Insets(0, 0, 6, 0);
        right.add(passwordField, g);

        messageLabel = new JLabel(" ", SwingConstants.CENTER);
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        messageLabel.setForeground(Color.RED);
        g.gridy = 5; right.add(messageLabel, g);

        JButton loginBtn = new JButton("Sign In");
        loginBtn.setFont(new Font("Arial", Font.BOLD, 13));
        loginBtn.setBackground(GREEN);
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setPreferredSize(new Dimension(0, 38));
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        g.gridy = 6; g.insets = new Insets(0, 0, 8, 0);
        right.add(loginBtn, g);

        JButton regBtn = new JButton("Create a new account");
        regBtn.setBorderPainted(false);
        regBtn.setContentAreaFilled(false);
        regBtn.setForeground(GREEN);
        regBtn.setFont(new Font("Arial", Font.PLAIN, 12));
        regBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        g.gridy = 7; right.add(regBtn, g);

        loginBtn.addActionListener(e -> doLogin());
        passwordField.addActionListener(e -> doLogin());
        usernameField.addActionListener(e -> passwordField.requestFocus());
        regBtn.addActionListener(e -> openRegister());

        root.add(left);
        root.add(right);
        setContentPane(root);
    }

    private JTextField styledField() {
        JTextField f = new JTextField();
        f.setFont(FONT_BODY);
        f.setBackground(Color.WHITE);
        f.setForeground(Color.BLACK);
        f.setPreferredSize(new Dimension(0, 34));
        f.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(GRAY_LINE, 1, true),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        return f;
    }

    private JPasswordField styledPass() {
        JPasswordField f = new JPasswordField();
        f.setFont(FONT_BODY);
        f.setBackground(Color.WHITE);
        f.setForeground(Color.BLACK);
        f.setPreferredSize(new Dimension(0, 34));
        f.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(GRAY_LINE, 1, true),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        return f;
    }

    private void doLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        if (username.isEmpty() || password.isEmpty()) {
            messageLabel.setText("Please enter username and password.");
            return;
        }
        if (dataStore.loginAdmin(username, password)) {
            dispose();
            new AdminDashboard(dataStore.getAdmin(), dataStore).setVisible(true);
            return;
        }
        Client client = dataStore.loginClient(username, password);
        if (client != null) {
            dispose();
            new ClientDashboard(client, dataStore).setVisible(true);
            return;
        }
        messageLabel.setText("Incorrect username or password.");
        passwordField.setText("");
    }

    private void openRegister() {
        RegisterDialog dlg = new RegisterDialog(this, dataStore);
        dlg.setVisible(true);
        if (dlg.wasSuccessful()) {
            usernameField.setText(dlg.getRegisteredUsername());
            messageLabel.setForeground(GREEN);
            messageLabel.setText("Account created! You can now sign in.");
        }
    }
}
