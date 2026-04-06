import javax.swing.*;
import java.awt.*;

//Popup form for adding a new pet to a client's account

public class AddPetDialog extends JDialog {

    private Client    client;
    private DataStore dataStore;
    private boolean   success = false;

    public AddPetDialog(JFrame parent, Client client, DataStore dataStore) {
        super(parent, "Add New Pet", true);
        this.client    = client;
        this.dataStore = dataStore;
        setSize(370, 420);
        setLocationRelativeTo(parent);
        setResizable(false);
        buildUI();
    }

    private void buildUI() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(5, 0, 5, 0);
        g.gridx = 0;

        JLabel title = new JLabel("Add New Pet");
        title.setFont(new Font("Arial", Font.BOLD, 15));
        title.setForeground(Color.BLACK);
        g.gridy = 0; panel.add(title, g);

        g.gridy = 1; panel.add(new JLabel("Pet Name:"), g);
        JTextField nameF = field(); g.gridy = 2; panel.add(nameF, g);

        g.gridy = 3; panel.add(new JLabel("Species:"), g);
        JComboBox<String> specC = combo(new String[]{
            Pet.SPECIES_DOG, Pet.SPECIES_CAT, Pet.SPECIES_BIRD,
            Pet.SPECIES_RABBIT, Pet.SPECIES_HAMSTER, Pet.SPECIES_OTHER});
        g.gridy = 4; panel.add(specC, g);

        g.gridy = 5; panel.add(new JLabel("Breed:"), g);
        JTextField breedF = field(); g.gridy = 6; panel.add(breedF, g);

        g.gridy = 7; panel.add(new JLabel("Gender:"), g);
        JComboBox<String> genderC = combo(new String[]{"Male", "Female"});
        g.gridy = 8; panel.add(genderC, g);

        g.gridy = 9; panel.add(new JLabel("Weight (kg):"), g);
        JTextField weightF = field(); g.gridy = 10; panel.add(weightF, g);

        g.gridy = 11; panel.add(new JLabel("Birthday (YYYY-MM-DD):"), g);
        JTextField bdF = field(); g.gridy = 12; panel.add(bdF, g);

        g.gridy = 13; panel.add(new JLabel("Allergies / Special Notes:"), g);
        JTextField notesF = field(); g.gridy = 14; panel.add(notesF, g);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        btns.setBackground(Color.WHITE);
        JButton cancelBtn = new JButton("Cancel");
        JButton saveBtn   = new JButton("Save Pet");
        cancelBtn.setFocusPainted(false);
        saveBtn.setFocusPainted(false);

        cancelBtn.addActionListener(e -> dispose());
        saveBtn.addActionListener(e -> {
            String name = nameF.getText().trim();
            String wStr = weightF.getText().trim();
            if (name.isEmpty() || wStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Name and weight are required.");
                return;
            }
            double weight;
            try { weight = Double.parseDouble(wStr); }
            catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Weight must be a number (e.g. 5.5).");
                return;
            }
            Pet pet = new Pet(name,
                (String) specC.getSelectedItem(),
                breedF.getText().trim(),
                (String) genderC.getSelectedItem(),
                weight,
                bdF.getText().trim().isEmpty() ? null : bdF.getText().trim(),
                client.getUsername());
            pet.setNotes(notesF.getText().trim());
            client.addPet(pet);
            success = true;
            JOptionPane.showMessageDialog(this, pet.getName() + " has been added!");
            dispose();
        });

        btns.add(cancelBtn); btns.add(saveBtn);
        g.gridy = 15; g.insets = new Insets(12, 0, 0, 0);
        panel.add(btns, g);

        setContentPane(new JScrollPane(panel));
    }

    // White background text field
    private JTextField field() {
        JTextField f = new JTextField();
        f.setBackground(Color.WHITE);
        f.setForeground(Color.BLACK);
        return f;
    }

    // White background, black text combo box - selection is always readable
    private JComboBox<String> combo(String[] items) {
        JComboBox<String> c = new JComboBox<>(items);
        c.setBackground(Color.WHITE);
        c.setForeground(Color.BLACK);
        c.setFont(new Font("Arial", Font.PLAIN, 13));
        return c;
    }

    public boolean wasSuccessful() { return success; }
}
