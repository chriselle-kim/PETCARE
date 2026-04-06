import javax.swing.*;
import java.awt.*;

public class RegisterDialog extends JDialog {

    private DataStore dataStore;
    private boolean   success;
    private String    registeredUsername;

    private JTextField     firstNameField, lastNameField, usernameField;
    private JTextField     emailField, phoneField;
    private JPasswordField passwordField, confirmField;

    public RegisterDialog(JFrame parent, DataStore dataStore) {
        super(parent, "Create Account", true);
        this.dataStore = dataStore;
        setSize(380, 430);
        setLocationRelativeTo(parent);
        setResizable(false);
        buildUI();
    }

    private void buildUI() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(4, 0, 4, 0);
        g.gridx = 0;

        JLabel title = new JLabel("Create New Account", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 15));
        title.setForeground(Color.BLACK);
        g.gridy = 0; panel.add(title, g);

        g.gridy = 1; panel.add(new JLabel("First Name:"), g);
        firstNameField = field(); g.gridy = 2; panel.add(firstNameField, g);

        g.gridy = 3; panel.add(new JLabel("Last Name:"), g);
        lastNameField = field(); g.gridy = 4; panel.add(lastNameField, g);

        g.gridy = 5; panel.add(new JLabel("Username:"), g);
        usernameField = field(); g.gridy = 6; panel.add(usernameField, g);

        g.gridy = 7; panel.add(new JLabel("Email:"), g);
        emailField = field(); g.gridy = 8; panel.add(emailField, g);

        g.gridy = 9; panel.add(new JLabel("Phone:"), g);
        phoneField = field(); g.gridy = 10; panel.add(phoneField, g);

        g.gridy = 11; panel.add(new JLabel("Password (min. 6 characters):"), g);
        passwordField = passField(); g.gridy = 12; panel.add(passwordField, g);

        g.gridy = 13; panel.add(new JLabel("Confirm Password:"), g);
        confirmField = passField(); g.gridy = 14; panel.add(confirmField, g);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        btns.setBackground(Color.WHITE);
        JButton cancelBtn = new JButton("Cancel");
        JButton createBtn = new JButton("Create Account");
        cancelBtn.setFocusPainted(false);
        createBtn.setFocusPainted(false);
        cancelBtn.addActionListener(e -> dispose());
        createBtn.addActionListener(e -> doRegister());
        btns.add(cancelBtn);
        btns.add(createBtn);

        g.gridy = 15; g.insets = new Insets(12, 0, 0, 0);
        panel.add(btns, g);

        setContentPane(new JScrollPane(panel));
    }

    private JTextField makeTextField() {
        JTextField f = new JTextField();
        f.setBackground(Color.WHITE);
        f.setForeground(Color.BLACK);
        return f;
    }

    // Renamed to avoid conflict - used internally
    private JTextField field()      { return makeTextField(); }
    private JPasswordField passField() {
        JPasswordField f = new JPasswordField();
        f.setBackground(Color.WHITE);
        f.setForeground(Color.BLACK);
        return f;
    }

    private void doRegister() {
        String fn = firstNameField.getText().trim();
        String ln = lastNameField.getText().trim();
        String un = usernameField.getText().trim();
        String em = emailField.getText().trim();
        String ph = phoneField.getText().trim();
        String pw = new String(passwordField.getPassword());
        String cf = new String(confirmField.getPassword());

        if (fn.isEmpty() || ln.isEmpty() || un.isEmpty() || pw.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all required fields.");
            return;
        }
        if (pw.length() < 6) {
            JOptionPane.showMessageDialog(this, "Password must be at least 6 characters.");
            return;
        }
        if (!pw.equals(cf)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match.");
            return;
        }

        Client c = new Client(un, pw, fn, ln, em, ph);
        if (!dataStore.addClient(c)) {
            JOptionPane.showMessageDialog(this, "Username already taken. Please choose another.");
            return;
        }

        success = true;
        registeredUsername = un;
        JOptionPane.showMessageDialog(this, "Account created! Welcome, " + fn + "!");
        dispose();
    }

    public boolean wasSuccessful()        { return success; }
    public String  getRegisteredUsername(){ return registeredUsername; }
}
