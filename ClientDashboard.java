import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class ClientDashboard extends JFrame {

    private Client      client;
    private DataStore   dataStore;
    private JPanel      contentArea;
    private JButton     activeNavBtn;

    // Shared color constants
    static final Color GREEN        = new Color(0x2E7D32);
    static final Color GREEN_DARK   = new Color(0x1B5E20);
    static final Color GREEN_LIGHT  = new Color(0xE8F5E9);
    static final Color BG           = new Color(0xF5F5F5);
    static final Color WHITE        = Color.WHITE;
    static final Color GRAY_LINE    = new Color(0xDDDDDD);
    static final Color TEXT_DARK    = new Color(0x212121);
    static final Color TEXT_GRAY    = new Color(0x757575);
    static final Font  FONT_TITLE   = new Font("Arial", Font.BOLD, 20);
    static final Font  FONT_SUB     = new Font("Arial", Font.BOLD, 14);
    static final Font  FONT_BODY    = new Font("Arial", Font.PLAIN, 13);
    static final Font  FONT_SMALL   = new Font("Arial", Font.PLAIN, 11);
    static final Font  FONT_LABEL   = new Font("Arial", Font.BOLD, 11);

    public ClientDashboard(Client client, DataStore dataStore) {
        this.client    = client;
        this.dataStore = dataStore;
        setTitle("PawfectCare - " + client.getFullName());
        setSize(980, 660);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(860, 560));
        buildUI();
        showHome();
    }


    // LAYOUT

    private void buildUI() {
        setLayout(new BorderLayout());

        // Top bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(GREEN);
        topBar.setPreferredSize(new Dimension(0, 52));
        topBar.setBorder(BorderFactory.createEmptyBorder(0, 18, 0, 18));

        JLabel logo = new JLabel("PawfectCare");
        logo.setFont(new Font("Arial", Font.BOLD, 18));
        logo.setForeground(WHITE);

        JLabel userLbl = new JLabel(client.getFullName() + "   |   " + client.getRewardPoints() + " pts");
        userLbl.setFont(FONT_BODY);
        userLbl.setForeground(new Color(0xC8E6C9));

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(FONT_SMALL);
        logoutBtn.setForeground(WHITE);
        logoutBtn.setBackground(GREEN_DARK);
        logoutBtn.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        logoutBtn.setFocusPainted(false);
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutBtn.addActionListener(e -> logout());

        JPanel rightTop = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 11));
        rightTop.setOpaque(false);
        rightTop.add(userLbl);
        rightTop.add(logoutBtn);

        topBar.add(logo, BorderLayout.WEST);
        topBar.add(rightTop, BorderLayout.EAST);

        // Sidebar
        JPanel sidebar = buildSidebar();

        // Content area
        contentArea = new JPanel(new BorderLayout());
        contentArea.setBackground(BG);

        add(topBar, BorderLayout.NORTH);
        add(sidebar, BorderLayout.WEST);
        add(contentArea, BorderLayout.CENTER);
    }

    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(GREEN_DARK);
        sidebar.setPreferredSize(new Dimension(180, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        String[][] items = {
            {"Home"},
            {"My Pets"},
            {"Book Service"},
            {"My Bookings"},
            {"Health Records"},
            {"Shop"},
            {"Messages"},
            {"Rewards"},
            {"Transactions"},
            {"My Profile"}
        };

        for (String[] item : items) {
            JButton btn = navBtn(item[0]);
            sidebar.add(btn);
        }
        sidebar.add(Box.createVerticalGlue());
        return sidebar;
    }

    private JButton navBtn(String label) {
        JButton btn = new JButton(label) {
            @Override protected void paintComponent(Graphics g) {
                if (this == activeNavBtn) g.setColor(GREEN);
                else if (getModel().isRollover()) g.setColor(new Color(0x2E7D32, true).darker());
                else g.setColor(GREEN_DARK);
                g.fillRect(0, 0, getWidth(), getHeight());
                super.paintComponent(g);
            }
        };
        btn.setFont(FONT_BODY);
        btn.setForeground(WHITE);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setMaximumSize(new Dimension(180, 40));
        btn.setPreferredSize(new Dimension(180, 40));
        btn.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> {
            activeNavBtn = btn;
            btn.repaint();
            navigate(label);
        });
        return btn;
    }

    private void navigate(String label) {
        switch (label) {
            case "Home"           -> showHome();
            case "My Pets"        -> showPets();
            case "Book Service"   -> showBooking();
            case "My Bookings"    -> showBookings();
            case "Health Records" -> showHealth();
            case "Shop"           -> showShop();
            case "Messages"       -> showMessages();
            case "Rewards"        -> showRewards();
            case "Transactions"   -> showTransactions();
            case "My Profile"     -> showProfile();
        }
    }

    private void showPanel(JPanel panel) {
        contentArea.removeAll();
        contentArea.add(panel, BorderLayout.CENTER);
        contentArea.revalidate();
        contentArea.repaint();
    }

    private void showHome()         { showPanel(buildHomePanel()); }
    private void showPets()         { showPanel(buildPetsPanel()); }
    private void showBooking()      { showPanel(buildBookingPanel()); }
    private void showBookings()     { showPanel(buildBookingsPanel()); }
    private void showHealth()       { showPanel(buildHealthPanel()); }
    private void showShop()         { showPanel(buildShopPanel()); }
    private void showMessages()     { showPanel(buildMessagesPanel()); }
    private void showRewards()      { showPanel(buildRewardsPanel()); }
    private void showTransactions() { showPanel(buildTransactionsPanel()); }
    private void showProfile()      { showPanel(buildProfilePanel()); }



    // HOME PANEL
    private JPanel buildHomePanel() {
        JPanel root = scrollPane();

        addSectionTitle(root, "Welcome back, " + client.getFirstName() + "!");
        root.add(gap(6));
        addMuted(root, "Here is a summary of your account.");
        root.add(gap(20));

        // Stats row
        JPanel stats = new JPanel(new GridLayout(1, 3, 12, 0));
        stats.setOpaque(false);
        stats.setAlignmentX(Component.LEFT_ALIGNMENT);
        stats.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        long upcoming = client.getBookings().stream()
            .filter(b -> b.getStatus().equals(Booking.STATUS_CONFIRMED)
                      || b.getStatus().equals(Booking.STATUS_PENDING)).count();

        stats.add(statCard("Pets", String.valueOf(client.getPets().size())));
        stats.add(statCard("Upcoming", String.valueOf(upcoming)));
        stats.add(statCard("Points", client.getRewardPoints() + " pts"));
        root.add(stats);
        root.add(gap(20));

        addSectionTitle(root, "Your Pets");
        root.add(gap(8));

        for (Pet p : client.getPets()) {
            JPanel card = card();
            card.setLayout(new BorderLayout(10, 0));
            card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
            JLabel name = new JLabel(p.getName());
            name.setFont(FONT_SUB);
            name.setForeground(p.isAngel() ? Color.GRAY : TEXT_DARK);
            JLabel detail = new JLabel(p.getSpecies() + "  |  " + p.getBreed()
                + "  |  " + p.getSize() + "  |  " + p.getWeight() + " kg");
            detail.setFont(FONT_SMALL);
            detail.setForeground(TEXT_GRAY);
            JPanel info = new JPanel(new GridLayout(2, 1));
            info.setOpaque(false);
            info.add(name); info.add(detail);
            JLabel status = new JLabel(p.isAngel() ? "Angel" : "Active");
            status.setFont(FONT_SMALL);
            status.setForeground(p.isAngel() ? Color.GRAY : GREEN);
            card.add(info, BorderLayout.CENTER);
            card.add(status, BorderLayout.EAST);
            root.add(card);
            root.add(gap(6));
        }

        root.add(Box.createVerticalGlue());
        return wrap(root);
    }

    private JPanel statCard(String label, String value) {
        JPanel card = new JPanel(new GridLayout(2, 1));
        card.setBackground(WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(GRAY_LINE, 1, true),
            BorderFactory.createEmptyBorder(14, 16, 14, 16)));
        JLabel val = new JLabel(value);
        val.setFont(new Font("Arial", Font.BOLD, 24));
        val.setForeground(GREEN);
        JLabel lbl = new JLabel(label);
        lbl.setFont(FONT_SMALL);
        lbl.setForeground(TEXT_GRAY);
        card.add(val); card.add(lbl);
        return card;
    }


    // MY PETS PANEL
    private JPanel buildPetsPanel() {
        JPanel root = scrollPane();
        JPanel hdr = hdrRow("My Pets");
        JButton addBtn = greenBtn("+ Add Pet");
        addBtn.addActionListener(e -> {
            AddPetDialog dlg = new AddPetDialog(this, client, dataStore);
            dlg.setVisible(true);
            if (dlg.wasSuccessful()) showPets();
        });
        hdr.add(addBtn, BorderLayout.EAST);
        root.add(hdr);
        root.add(gap(15));

        for (Pet p : client.getPets()) {
            JPanel card = card();
            card.setLayout(new BorderLayout(12, 4));
            card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

            JPanel left = new JPanel(new GridLayout(3, 1));
            left.setOpaque(false);
            JLabel name = new JLabel(p.getName() + (p.isAngel() ? "  [Angel]" : ""));
            name.setFont(FONT_SUB);
            name.setForeground(p.isAngel() ? Color.GRAY : TEXT_DARK);
            JLabel row1 = new JLabel(p.getSpecies() + "  |  " + p.getBreed() + "  |  " + p.getGender());
            row1.setFont(FONT_SMALL); row1.setForeground(TEXT_GRAY);
            JLabel row2 = new JLabel(p.getWeight() + " kg  |  Size: " + p.getSize()
                + "  |  Birthday: " + (p.getBirthday() != null ? p.getBirthday() : "--"));
            row2.setFont(FONT_SMALL); row2.setForeground(TEXT_GRAY);
            left.add(name); left.add(row1); left.add(row2);

            JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
            btns.setOpaque(false);
            if (!p.isAngel()) {
                JButton angelBtn = outlineBtn("Mark as Angel");
                angelBtn.addActionListener(e -> {
                    int ok = JOptionPane.showConfirmDialog(this,
                        "Mark " + p.getName() + " as an angel?\nThis means they have passed away.",
                        "Confirm", JOptionPane.YES_NO_OPTION);
                    if (ok == JOptionPane.YES_OPTION) {
                        p.markAsAngel();
                        JOptionPane.showMessageDialog(this,
                            p.getName() + " will always be remembered.");
                        showPets();
                    }
                });
                btns.add(angelBtn);
            }

            card.add(left, BorderLayout.CENTER);
            card.add(btns, BorderLayout.EAST);
            root.add(card);
            root.add(gap(8));
        }
        root.add(Box.createVerticalGlue());
        return wrap(root);
    }



    // BOOK SERVICE PANEL
    private JPanel buildBookingPanel() {
        JPanel root = scrollPane();
        root.add(hdrRow("Book a Service"));
        root.add(gap(15));

        JPanel form = card();
        form.setLayout(new GridBagLayout());
        form.setAlignmentX(Component.LEFT_ALIGNMENT);
        form.setMaximumSize(new Dimension(680, 700));
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(6, 6, 6, 6);

        // Pet
        g.gridx = 0; g.gridy = 0; form.add(fieldLabel("Select Pet:"), g);
        JComboBox<Pet> petC = new JComboBox<>();
        petC.setBackground(WHITE); petC.setForeground(Color.BLACK); petC.setFont(FONT_BODY);
        for (Pet p : client.getActivePets()) petC.addItem(p);
        g.gridx = 1; form.add(petC, g);

        // Service type
        g.gridx = 0; g.gridy = 1; form.add(fieldLabel("Service Type:"), g);
        String[] svcOpts = {
            "Grooming - Bath Only",
            "Grooming - Full Groom",
            "Grooming - Nail Trim",
            "Grooming - Dental Cleaning",
            "Grooming - Basic Package",
            "Grooming - Premium Package",
            "Vet - " + VetService.WELLNESS_CHECKUP,
            "Vet - " + VetService.SICK_VISIT,
            "Vet - " + VetService.EMERGENCY,
            "Vet - " + VetService.DEWORMING,
            "Vet - " + VetService.MICROCHIPPING,
            "Vet - " + VetService.SPAY_NEUTER,
            "Vet - " + VetService.DENTAL_CLEANING,
            "Vet - " + VetService.WOUND_TREATMENT,
            "Vet - " + VetService.EAR_TREATMENT,
            "Vet - " + VetService.EYE_TREATMENT,
            "Vet - " + VetService.FLEA_TREATMENT,
            "Vet - " + VetService.ALLERGY_TREATMENT,
            "Vet - " + VetService.SURGERY,
            "Vet - " + VetService.LAB_WORK,
            "Vet - " + VetService.XRAY,
            "Vet - " + VetService.ULTRASOUND,
            "Vet - " + VetService.BLOOD_TEST,
            "Vaccine - " + VaccineService.ANTI_RABIES,
            "Vaccine - " + VaccineService.DHPP,
            "Vaccine - " + VaccineService.DHLPP,
            "Vaccine - " + VaccineService.LEPTOSPIROSIS,
            "Vaccine - " + VaccineService.FVRCP,
            "Vaccine - " + VaccineService.FELV,
            "Boarding - 1 day", "Boarding - 3 days", "Boarding - 7 days",
            "Daycare - 1 day", "Daycare - 5 days",
            "Training - " + TrainingService.BASIC_OBEDIENCE + " (1 session)",
            "Training - " + TrainingService.ADVANCED_OBEDIENCE + " (1 session)",
            "Training - " + TrainingService.POTTY_TRAINING + " (1 session)",
            "Training - " + TrainingService.BEHAVIORAL_CORRECTION + " (1 session)",
            "Training - " + TrainingService.TRICK_TRAINING + " (1 session)",
            "Pet Taxi",
            "House Sitting - 1 day", "House Sitting - 3 days",
            "Pet Sitting - 1 day", "Pet Sitting - 3 days"
        };
        JComboBox<String> svcC = combo(svcOpts);
        g.gridx = 1; form.add(svcC, g);

        // Booking type
        g.gridx = 0; g.gridy = 2; form.add(fieldLabel("Booking Type:"), g);
        JComboBox<String> typeC = combo(new String[]{Booking.TYPE_APPOINTMENT, Booking.TYPE_WALK_IN});
        g.gridx = 1; form.add(typeC, g);

        // Date / Time
        g.gridx = 0; g.gridy = 3; form.add(fieldLabel("Date (YYYY-MM-DD):"), g);
        JTextField dateF = formField("2025-09-01");
        g.gridx = 1; form.add(dateF, g);

        g.gridx = 0; g.gridy = 4; form.add(fieldLabel("Time (HH:MM):"), g);
        JTextField timeF = formField("10:00");
        g.gridx = 1; form.add(timeF, g);

        // Staff
        g.gridx = 0; g.gridy = 5; form.add(fieldLabel("Preferred Staff (optional):"), g);
        String[] staffNames = new String[dataStore.getAllStaff().size() + 1];
        staffNames[0] = "-- No preference --";
        for (int i = 0; i < dataStore.getAllStaff().size(); i++)
            staffNames[i+1] = dataStore.getAllStaff().get(i).toString();
        JComboBox<String> staffC = combo(staffNames);
        g.gridx = 1; form.add(staffC, g);

        // Notes
        g.gridx = 0; g.gridy = 6; form.add(fieldLabel("Notes (optional):"), g);
        JTextField notesF = formField("");
        g.gridx = 1; form.add(notesF, g);

        // Price preview
        g.gridx = 0; g.gridy = 7; g.gridwidth = 2;
        JLabel priceLabel = new JLabel("Estimated price: --");
        priceLabel.setFont(new Font("Arial", Font.BOLD, 13));
        priceLabel.setForeground(GREEN);
        form.add(priceLabel, g);

        Runnable updatePrice = () -> {
            Pet pet = (Pet) petC.getSelectedItem();
            String svc = (String) svcC.getSelectedItem();
            if (pet == null || svc == null) return;
            double price = buildService(svc).calculatePrice(pet.getSize());
            priceLabel.setText("Estimated price: P" + String.format("%,.2f", price));
        };
        petC.addActionListener(e -> updatePrice.run());
        svcC.addActionListener(e -> updatePrice.run());
        updatePrice.run();

        // Book button
        JButton bookBtn = greenBtn("Confirm Booking");
        bookBtn.setPreferredSize(new Dimension(0, 40));
        g.gridy = 8; form.add(bookBtn, g);

        bookBtn.addActionListener(e -> {
            Pet pet = (Pet) petC.getSelectedItem();
            if (pet == null) { JOptionPane.showMessageDialog(this, "No active pets available."); return; }
            String type = (String) typeC.getSelectedItem();
            String date = Booking.TYPE_WALK_IN.equals(type)
                ? java.time.LocalDate.now().toString() : dateF.getText().trim();
            String time = Booking.TYPE_WALK_IN.equals(type)
                ? java.time.LocalTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm"))
                : timeF.getText().trim();

            if (!Booking.TYPE_WALK_IN.equals(type) && dataStore.isTimeSlotTaken(date, time)) {
                JOptionPane.showMessageDialog(this, "That time slot is already taken. Please choose another.");
                return;
            }

            Service svc = buildService((String) svcC.getSelectedItem());
            Booking booking = new Booking(client.getUsername(), pet.getName(), svc, date, time, type);
            booking.calculateTotal(pet.getSize());
            booking.setNotes(notesF.getText().trim());
            String staff = (String) staffC.getSelectedItem();
            if (!staff.startsWith("--")) booking.setAssignedStaff(staff);
            if (Booking.TYPE_APPOINTMENT.equals(type)) booking.confirm();

            dataStore.addBooking(booking);
            client.addBooking(booking);
            int pts = svc.getPointsEarned(pet.getSize());
            client.addPoints(pts);

            JOptionPane.showMessageDialog(this,
                "Booking confirmed!\n"
                + "ID:      " + booking.getBookingId() + "\n"
                + "Pet:     " + pet.getName() + "\n"
                + "Service: " + svc.getName() + "\n"
                + "Date:    " + date + " at " + time + "\n"
                + "Total:   P" + String.format("%,.2f", booking.getTotalAmount()) + "\n"
                + "Points:  +" + pts);
        });

        root.add(form);
        root.add(Box.createVerticalGlue());
        return wrap(root);
    }

    private Service buildService(String name) {
        if (name.startsWith("Grooming - ")) {
            String type = name.replace("Grooming - ", "");
            return new GroomingService(type, type.contains("Package"));
        } else if (name.startsWith("Vet - ")) {
            return new VetService(name.replace("Vet - ", ""));
        } else if (name.startsWith("Vaccine - ")) {
            return new VaccineService(name.replace("Vaccine - ", ""));
        } else if (name.startsWith("Boarding - ")) {
            int d = name.contains("7") ? 7 : name.contains("3") ? 3 : 1;
            return new BoardingService(d, false, false);
        } else if (name.startsWith("Daycare - ")) {
            return new DaycareService(name.contains("5") ? 5 : 1);
        } else if (name.startsWith("Training - ")) {
            String type = name.replace("Training - ", "").replaceAll(" \\(.*\\)", "");
            return new TrainingService(type, 1);
        } else if (name.equals("Pet Taxi")) {
            return new TaxiService("Client Home", "PawfectCare", 5.0);
        } else if (name.startsWith("House Sitting - ")) {
            return new HouseSittingService(name.contains("3") ? 3 : 1);
        } else {
            return new PetSittingService(name.contains("3") ? 3 : 1);
        }
    }



    // MY BOOKINGS PANEL
    private JPanel buildBookingsPanel() {
        JPanel root = scrollPane();
        root.add(hdrRow("My Bookings"));
        root.add(gap(15));

        ArrayList<Booking> mine = dataStore.getBookingsForClient(client.getUsername());
        if (mine.isEmpty()) { addMuted(root, "No bookings yet."); }
        else {
            String[] cols = {"ID","Pet","Service","Date","Time","Total","Type","Status"};
            DefaultTableModel model = new DefaultTableModel(cols, 0) {
                public boolean isCellEditable(int r, int c) { return false; }
            };
            for (Booking b : mine)
                model.addRow(new Object[]{b.getBookingId(), b.getPetName(),
                    b.getService().getName(), b.getDate(), b.getTime(),
                    "P" + String.format("%,.2f", b.getTotalAmount()),
                    b.getBookingType(), b.getStatus()});

            JTable table = styledTable(model);

            JButton cancelBtn = outlineBtn("Cancel");
            JButton resBtn    = outlineBtn("Reschedule");

            cancelBtn.addActionListener(e -> {
                int row = table.getSelectedRow();
                if (row < 0) { JOptionPane.showMessageDialog(this, "Select a booking first."); return; }
                Booking b = mine.get(row);
                if (!b.getStatus().equals(Booking.STATUS_PENDING) && !b.getStatus().equals(Booking.STATUS_CONFIRMED)) {
                    JOptionPane.showMessageDialog(this, "Cannot cancel a " + b.getStatus() + " booking."); return;
                }
                int ok = JOptionPane.showConfirmDialog(this,
                    "Cancel booking " + b.getBookingId() + "?\n"
                    + "A cancellation fee of 20% (P" + String.format("%,.2f", b.getTotalAmount() * 0.20) + ") will apply.",
                    "Confirm Cancellation", JOptionPane.YES_NO_OPTION);
                if (ok == JOptionPane.YES_OPTION) {
                    b.cancel();
                    model.setValueAt("Cancelled", row, 7);
                    JOptionPane.showMessageDialog(this, "Booking cancelled.");
                }
            });

            resBtn.addActionListener(e -> {
                int row = table.getSelectedRow();
                if (row < 0) { JOptionPane.showMessageDialog(this, "Select a booking first."); return; }
                Booking b = mine.get(row);
                if (!b.getStatus().equals(Booking.STATUS_PENDING) && !b.getStatus().equals(Booking.STATUS_CONFIRMED)) {
                    JOptionPane.showMessageDialog(this, "Cannot reschedule a " + b.getStatus() + " booking."); return;
                }
                String nd = JOptionPane.showInputDialog(this, "New date (YYYY-MM-DD):", b.getDate());
                String nt = JOptionPane.showInputDialog(this, "New time (HH:MM):", b.getTime());
                if (nd != null && nt != null && !nd.isEmpty() && !nt.isEmpty()) {
                    if (dataStore.isTimeSlotTaken(nd, nt)) {
                        JOptionPane.showMessageDialog(this, "That slot is already taken."); return;
                    }
                    b.reschedule(nd, nt);
                    model.setValueAt(nd, row, 3); model.setValueAt(nt, row, 4);
                    JOptionPane.showMessageDialog(this, "Rescheduled to " + nd + " at " + nt + ".\n"
                        + "Reschedule fee of 10% (P" + String.format("%,.2f", b.getTotalAmount() * 0.10) + ") applies.");
                }
            });

            JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
            btns.setOpaque(false);
            btns.add(cancelBtn); btns.add(resBtn);

            JScrollPane sp = new JScrollPane(table);
            sp.setAlignmentX(Component.LEFT_ALIGNMENT);
            sp.setBorder(new LineBorder(GRAY_LINE, 1));
            root.add(sp);
            root.add(gap(8));
            root.add(btns);
        }
        root.add(Box.createVerticalGlue());
        return wrap(root);
    }


    // HEALTH RECORDS PANEL
    private JPanel buildHealthPanel() {
        JPanel root = scrollPane();
        root.add(hdrRow("Health Records"));
        root.add(gap(12));

        JPanel topRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        topRow.setOpaque(false);
        topRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        topRow.add(new JLabel("Select Pet:  "));

        JComboBox<Pet> petC = new JComboBox<>();
        petC.setBackground(WHITE); petC.setForeground(Color.BLACK); petC.setFont(FONT_BODY);
        for (Pet p : client.getPets()) petC.addItem(p);
        topRow.add(petC);
        root.add(topRow);
        root.add(gap(15));

        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setBackground(WHITE);
        area.setForeground(TEXT_DARK);
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        area.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        JScrollPane sp = new JScrollPane(area);
        sp.setBorder(new LineBorder(GRAY_LINE, 1));
        sp.setAlignmentX(Component.LEFT_ALIGNMENT);

        Runnable show = () -> {
            Pet p = (Pet) petC.getSelectedItem();
            if (p == null) return;
            StringBuilder sb = new StringBuilder();
            sb.append("=== ").append(p.getName()).append(" ===\n");
            sb.append("Species:  ").append(p.getSpecies()).append("\n");
            sb.append("Breed:    ").append(p.getBreed()).append("\n");
            sb.append("Weight:   ").append(p.getWeight()).append(" kg  (").append(p.getSize()).append(")\n");
            sb.append("Gender:   ").append(p.getGender()).append("\n");
            sb.append("Birthday: ").append(p.getBirthday() != null ? p.getBirthday() : "--").append("\n");
            sb.append("Status:   ").append(p.isAngel() ? "Angel" : "Active").append("\n");
            if (!p.getNotes().isEmpty()) sb.append("Notes:    ").append(p.getNotes()).append("\n");

            sb.append("\n--- Vaccine Records ---\n");
            if (p.getVaccineRecords().isEmpty()) sb.append("  No records yet.\n");
            else for (VaccineRecord v : p.getVaccineRecords())
                sb.append("  Vaccine:  ").append(v.getVaccineName()).append("\n")
                  .append("  Date:     ").append(v.getDateGiven()).append("\n")
                  .append("  Next due: ").append(v.getNextDueDate()).append("\n")
                  .append("  Given by: ").append(v.getGivenBy()).append("\n\n");

            sb.append("\n--- Medical History ---\n");
            if (p.getMedicalHistory().isEmpty()) sb.append("  No records yet.\n");
            else for (MedicalRecord m : p.getMedicalHistory())
                sb.append("  Date:      ").append(m.getDate()).append("\n")
                  .append("  Type:      ").append(m.getType()).append("\n")
                  .append("  Vet/Staff: ").append(m.getVetName()).append("\n")
                  .append("  Details:   ").append(m.getDiagnosis()).append("\n")
                  .append("  Treatment: ").append(m.getTreatment()).append("\n\n");

            area.setText(sb.toString());
            area.setCaretPosition(0);
        };
        petC.addActionListener(e -> show.run());
        show.run();

        JButton addVaxBtn = outlineBtn("Add Vaccine Record");
        JButton addMedBtn = outlineBtn("Add Medical Record");

        addVaxBtn.addActionListener(e -> {
            Pet p = (Pet) petC.getSelectedItem();
            if (p == null) return;
            JTextField vName  = formField("e.g. Anti-Rabies");
            JTextField vDate  = formField(java.time.LocalDate.now().toString());
            JTextField vDue   = formField(java.time.LocalDate.now().plusYears(1).toString());
            JTextField vBy    = formField("Dr. Reynaldo Tuden");
            JTextField vBatch = formField("");
            JPanel form = quickForm(
                new String[]{"Vaccine Name:", "Date Given:", "Next Due Date:", "Given By:", "Batch No.:"},
                new JTextField[]{vName, vDate, vDue, vBy, vBatch});
            int r = JOptionPane.showConfirmDialog(this, form, "Add Vaccine Record for " + p.getName(),
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (r == JOptionPane.OK_OPTION && !vName.getText().trim().isEmpty()) {
                p.addVaccineRecord(new VaccineRecord(p.getName(), vName.getText().trim(),
                    vDate.getText().trim(), vDue.getText().trim(),
                    vBy.getText().trim(), vBatch.getText().trim(), ""));
                show.run();
            }
        });

        addMedBtn.addActionListener(e -> {
            Pet p = (Pet) petC.getSelectedItem();
            if (p == null) return;
            JTextField mDate  = formField(java.time.LocalDate.now().toString());
            JTextField mType  = formField("Checkup");
            JTextField mVet   = formField("Dr. Reynaldo Tuden");
            JTextField mDiag  = formField("");
            JTextField mTreat = formField("");
            JTextField mPresc = formField("None");
            JPanel form = quickForm(
                new String[]{"Date:", "Type:", "Vet:", "Diagnosis:", "Treatment:", "Prescription:"},
                new JTextField[]{mDate, mType, mVet, mDiag, mTreat, mPresc});
            int r = JOptionPane.showConfirmDialog(this, form, "Add Medical Record for " + p.getName(),
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (r == JOptionPane.OK_OPTION && !mDiag.getText().trim().isEmpty()) {
                p.addMedicalRecord(new MedicalRecord(p.getName(), mType.getText().trim(),
                    mDate.getText().trim(), mVet.getText().trim(),
                    mDiag.getText().trim(), mTreat.getText().trim(),
                    mPresc.getText().trim(), "", 0));
                show.run();
            }
        });

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        btns.setOpaque(false);
        btns.add(addVaxBtn); btns.add(addMedBtn);

        root.add(sp);
        root.add(gap(8));
        root.add(btns);
        root.add(Box.createVerticalGlue());
        return wrap(root);
    }



    // SHOP PANEL
    private JPanel buildShopPanel() {
        JPanel root = scrollPane();
        root.add(hdrRow("Shop"));
        root.add(gap(10));

        JPanel filterRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        filterRow.setOpaque(false);
        filterRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        filterRow.add(new JLabel("Filter:  "));
        String[] cats = {"All", Product.CAT_FOOD_DOG, Product.CAT_FOOD_CAT,
            Product.CAT_FOOD_OTHER, Product.CAT_MEDICINE, Product.CAT_SUPPLEMENTS,
            Product.CAT_GROOMING, Product.CAT_ACCESSORIES, Product.CAT_TOYS,
            Product.CAT_TREATS, Product.CAT_PHARMACY};
        JComboBox<String> catC = combo(cats);
        filterRow.add(catC);
        root.add(filterRow);
        root.add(gap(12));

        String[] cols = {"Name","Category","Brand","Price","Stock","Rx?","Redeemable"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        ArrayList<Product>[] currentProducts = new ArrayList[]{dataStore.getAllProducts()};

        Runnable load = () -> {
            model.setRowCount(0);
            String sel = (String) catC.getSelectedItem();
            currentProducts[0] = "All".equals(sel) ? dataStore.getAllProducts() : dataStore.getProductsByCategory(sel);
            for (Product p : currentProducts[0])
                model.addRow(new Object[]{p.getName(), p.getCategory(), p.getBrand(),
                    "P" + String.format("%,.2f", p.getPrice()), p.getStock(),
                    p.requiresPrescription() ? "Yes" : "--",
                    p.isRedeemable() ? p.getPointsCost() + " pts" : "--"});
        };
        catC.addActionListener(e -> load.run());
        load.run();

        JTable table = styledTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setAlignmentX(Component.LEFT_ALIGNMENT);
        sp.setBorder(new LineBorder(GRAY_LINE, 1));

        JButton buyBtn = greenBtn("Add to Cart / Redeem");
        buyBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Select a product first."); return; }
            Product p = currentProducts[0].get(row);
            if (!p.isInStock()) { JOptionPane.showMessageDialog(this, p.getName() + " is out of stock."); return; }
            if (p.requiresPrescription()) { JOptionPane.showMessageDialog(this, "Prescription required. Present your Rx at the counter."); return; }
            if (p.isRedeemable()) {
                if (client.redeemPoints(p.getPointsCost()))
                    JOptionPane.showMessageDialog(this, "Redeemed: " + p.getName() + "\nPoints used: " + p.getPointsCost());
                else
                    JOptionPane.showMessageDialog(this, "Not enough points. You need " + p.getPointsCost() + " pts.");
            } else {
                JOptionPane.showMessageDialog(this, "Added to cart: " + p.getName() + "\nCheckout at the counter.");
            }
        });

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        btns.setOpaque(false); btns.add(buyBtn);
        root.add(sp);
        root.add(gap(8));
        root.add(btns);
        root.add(Box.createVerticalGlue());
        return wrap(root);
    }


    // MESSAGES PANEL
    private JPanel buildMessagesPanel() {
        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(BG);
        root.setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));

        JLabel title = new JLabel("Messages");
        title.setFont(FONT_TITLE);
        title.setForeground(TEXT_DARK);
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 14, 0));

        // Chat display area
        JTextArea chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setBackground(WHITE);
        chatArea.setForeground(TEXT_DARK);
        chatArea.setFont(FONT_BODY);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        // Load this client's messages from their own list
        ArrayList<ChatMessage> msgs = dataStore.getMessagesForClient(client.getUsername());
        StringBuilder sb = new StringBuilder();
        for (ChatMessage m : msgs)
            sb.append(m.getDisplayText()).append("\n\n");
        chatArea.setText(sb.toString());
        chatArea.setCaretPosition(chatArea.getDocument().getLength());

        JScrollPane sp = new JScrollPane(chatArea);
        sp.setBorder(new LineBorder(GRAY_LINE, 1));

        // Input row
        JTextField msgField = new JTextField();
        msgField.setFont(FONT_BODY);
        msgField.setBackground(WHITE);
        msgField.setForeground(Color.BLACK);
        msgField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(GRAY_LINE, 1, true),
            BorderFactory.createEmptyBorder(6, 8, 6, 8)));

        JButton sendBtn = greenBtn("Send");

        // When send is clicked: save to client's list via DataStore, display immediately
        Runnable send = () -> {
            String text = msgField.getText().trim();
            if (text.isEmpty()) return;
            // Save the message to this client's own ArrayList in DataStore
            dataStore.sendClientMessage(client.getUsername(), text);
            // Show it in the chat display
            String ts = java.time.LocalDateTime.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
            chatArea.append("[" + ts + "] " + client.getUsername() + ":\n  " + text + "\n\n");
            chatArea.setCaretPosition(chatArea.getDocument().getLength());
            msgField.setText("");
        };
        sendBtn.addActionListener(e -> send.run());
        msgField.addActionListener(e -> send.run());

        JPanel inputRow = new JPanel(new BorderLayout(8, 0));
        inputRow.setBackground(BG);
        inputRow.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        inputRow.add(new JLabel("Message: "), BorderLayout.WEST);
        inputRow.add(msgField, BorderLayout.CENTER);
        inputRow.add(sendBtn, BorderLayout.EAST);

        root.add(title, BorderLayout.NORTH);
        root.add(sp, BorderLayout.CENTER);
        root.add(inputRow, BorderLayout.SOUTH);
        return root;
    }



    // REWARDS PANEL
    private JPanel buildRewardsPanel() {
        JPanel root = scrollPane();
        root.add(hdrRow("Reward Points"));
        root.add(gap(15));

        JPanel balCard = card();
        balCard.setLayout(new GridLayout(2, 1, 0, 4));
        balCard.setMaximumSize(new Dimension(340, 90));
        balCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel bal = new JLabel(client.getRewardPoints() + " points");
        bal.setFont(new Font("Arial", Font.BOLD, 30));
        bal.setForeground(GREEN);
        JLabel val = new JLabel("Value: P" + String.format("%,.2f", client.getRewardPoints() * 0.5));
        val.setFont(FONT_SMALL); val.setForeground(TEXT_GRAY);
        balCard.add(bal); balCard.add(val);
        root.add(balCard);
        root.add(gap(20));

        addSectionTitle(root, "How to earn points");
        root.add(gap(8));
        String[] rules = {
            "Grooming    - 1 point per P10 spent",
            "Vet Visit   - 1 point per P10 spent",
            "Vaccination - 50 points per vaccine",
            "Boarding    - 1 point per P8 spent",
            "Training    - 1 point per P8 spent"
        };
        for (String r : rules) { addMuted(root, "  " + r); root.add(gap(3)); }
        root.add(gap(14));
        addMuted(root, "Note: 1 point = P0.50 discount. Redeem in the Shop tab.");
        root.add(Box.createVerticalGlue());
        return wrap(root);
    }


    // TRANSACTIONS PANEL
    private JPanel buildTransactionsPanel() {
        JPanel root = scrollPane();
        root.add(hdrRow("Transaction History"));
        root.add(gap(15));

        ArrayList<Transaction> txns = dataStore.getTransactionsForClient(client.getUsername());
        if (txns.isEmpty()) { addMuted(root, "No transactions yet."); }
        else {
            String[] cols = {"Transaction ID","Booking ID","Pet","Date","Total","Payment","Status","Points"};
            DefaultTableModel model = new DefaultTableModel(cols, 0) {
                public boolean isCellEditable(int r, int c) { return false; }
            };
            for (Transaction t : txns)
                model.addRow(new Object[]{t.getTransactionId(), t.getBookingId(),
                    t.getPetName(), t.getDate(),
                    "P" + String.format("%,.2f", t.getGrandTotal()),
                    t.getPaymentMethod(), t.getStatus(), "+" + t.getPointsEarned()});

            JTable table = styledTable(model);
            table.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    if (e.getClickCount() == 2) {
                        int row = table.getSelectedRow();
                        if (row < 0) return;
                        Transaction t = txns.get(row);
                        Booking bk = null;
                        for (Booking b : client.getBookings())
                            if (b.getBookingId().equals(t.getBookingId())) { bk = b; break; }
                        Pet pet = null;
                        for (Pet p : client.getPets())
                            if (p.getName().equals(t.getPetName())) { pet = p; break; }
                        String inv = (bk != null)
                            ? t.generateInvoice(client, pet, bk)
                            : "Transaction: " + t.getTransactionId();
                        JTextArea ta = new JTextArea(inv);
                        ta.setEditable(false); ta.setFont(new Font("Monospaced", Font.PLAIN, 12));
                        JScrollPane isp = new JScrollPane(ta);
                        isp.setPreferredSize(new Dimension(460, 380));
                        JOptionPane.showMessageDialog(ClientDashboard.this, isp,
                            "Invoice - " + t.getTransactionId(), JOptionPane.PLAIN_MESSAGE);
                    }
                }
            });

            JScrollPane sp = new JScrollPane(table);
            sp.setAlignmentX(Component.LEFT_ALIGNMENT);
            sp.setBorder(new LineBorder(GRAY_LINE, 1));
            root.add(sp);
            root.add(gap(6));
            addMuted(root, "  Double-click a row to view the full invoice.");
        }
        root.add(Box.createVerticalGlue());
        return wrap(root);
    }


    // MY PROFILE PANEL
    private JPanel buildProfilePanel() {
        JPanel root = scrollPane();
        root.add(hdrRow("My Profile"));
        root.add(gap(15));

        JPanel form = card();
        form.setLayout(new GridBagLayout());
        form.setAlignmentX(Component.LEFT_ALIGNMENT);
        form.setMaximumSize(new Dimension(500, 400));
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(5, 5, 5, 5);

        g.gridx = 0; g.gridy = 0; form.add(fieldLabel("First Name:"), g);
        JTextField fnF = formField(client.getFirstName()); g.gridx = 1; form.add(fnF, g);
        g.gridx = 0; g.gridy = 1; form.add(fieldLabel("Last Name:"), g);
        JTextField lnF = formField(client.getLastName()); g.gridx = 1; form.add(lnF, g);
        g.gridx = 0; g.gridy = 2; form.add(fieldLabel("Email:"), g);
        JTextField emF = formField(client.getEmail()); g.gridx = 1; form.add(emF, g);
        g.gridx = 0; g.gridy = 3; form.add(fieldLabel("Phone:"), g);
        JTextField phF = formField(client.getPhone()); g.gridx = 1; form.add(phF, g);

        JButton saveBtn = greenBtn("Save Changes");
        g.gridx = 0; g.gridy = 4; g.gridwidth = 2; form.add(saveBtn, g);
        saveBtn.addActionListener(e -> {
            client.setFirstName(fnF.getText().trim());
            client.setLastName(lnF.getText().trim());
            client.setEmail(emF.getText().trim());
            client.setPhone(phF.getText().trim());
            JOptionPane.showMessageDialog(this, "Profile updated.");
            setTitle("PawfectCare - " + client.getFullName());
        });

        g.gridy = 5; g.gridwidth = 2;
        JLabel pwTitle = new JLabel("Change Password");
        pwTitle.setFont(FONT_SUB); form.add(pwTitle, g);

        g.gridwidth = 1; g.gridx = 0; g.gridy = 6; form.add(fieldLabel("New Password:"), g);
        JPasswordField newPw = new JPasswordField(); newPw.setBackground(WHITE); newPw.setForeground(Color.BLACK);
        g.gridx = 1; form.add(newPw, g);
        g.gridx = 0; g.gridy = 7; form.add(fieldLabel("Confirm:"), g);
        JPasswordField cfPw = new JPasswordField(); cfPw.setBackground(WHITE); cfPw.setForeground(Color.BLACK);
        g.gridx = 1; form.add(cfPw, g);

        JButton changePwBtn = outlineBtn("Change Password");
        g.gridx = 0; g.gridy = 8; g.gridwidth = 2; form.add(changePwBtn, g);
        changePwBtn.addActionListener(e -> {
            String pw = new String(newPw.getPassword());
            String cf = new String(cfPw.getPassword());
            if (pw.length() < 6) { JOptionPane.showMessageDialog(this, "Password must be at least 6 characters."); return; }
            if (!pw.equals(cf))  { JOptionPane.showMessageDialog(this, "Passwords do not match."); return; }
            client.setPassword(pw);
            JOptionPane.showMessageDialog(this, "Password changed.");
        });

        root.add(form);
        root.add(Box.createVerticalGlue());
        return wrap(root);
    }



    // SHARED HELPERS

    private JPanel scrollPane() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(BG);
        p.setBorder(BorderFactory.createEmptyBorder(22, 22, 22, 22));
        return p;
    }

    private JPanel wrap(JPanel inner) {
        JScrollPane sp = new JScrollPane(inner);
        sp.setBorder(null);
        sp.getViewport().setBackground(BG);
        JPanel w = new JPanel(new BorderLayout());
        w.setBackground(BG);
        w.add(sp, BorderLayout.CENTER);
        return w;
    }

    private JPanel card() {
        JPanel p = new JPanel();
        p.setBackground(WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(GRAY_LINE, 1, true),
            BorderFactory.createEmptyBorder(14, 16, 14, 16)));
        return p;
    }

    private JPanel hdrRow(String title) {
        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        JLabel lbl = new JLabel(title);
        lbl.setFont(FONT_TITLE); lbl.setForeground(TEXT_DARK);
        row.add(lbl, BorderLayout.WEST);
        return row;
    }

    private void addSectionTitle(JPanel p, String text) {
        JLabel l = new JLabel(text);
        l.setFont(FONT_SUB); l.setForeground(TEXT_DARK);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(l);
    }

    private void addMuted(JPanel p, String text) {
        JLabel l = new JLabel(text);
        l.setFont(FONT_BODY); l.setForeground(TEXT_GRAY);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(l);
    }

    private Box.Filler gap(int h) {
        return (Box.Filler) Box.createVerticalStrut(h);
    }

    private JButton greenBtn(String text) {
        JButton b = new JButton(text);
        b.setFont(FONT_BODY); b.setBackground(GREEN); b.setForeground(WHITE);
        b.setFocusPainted(false); b.setBorderPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(7, 16, 7, 16));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private JButton outlineBtn(String text) {
        JButton b = new JButton(text);
        b.setFont(FONT_BODY); b.setBackground(WHITE); b.setForeground(GREEN_DARK);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(GREEN, 1, true),
            BorderFactory.createEmptyBorder(5, 14, 5, 14)));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private JComboBox<String> combo(String[] items) {
        JComboBox<String> c = new JComboBox<>(items);
        c.setBackground(WHITE); c.setForeground(Color.BLACK); c.setFont(FONT_BODY);
        return c;
    }

    private JTextField formField(String val) {
        JTextField f = new JTextField(val);
        f.setFont(FONT_BODY); f.setBackground(WHITE); f.setForeground(Color.BLACK);
        f.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(GRAY_LINE, 1, true),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        return f;
    }

    private JLabel fieldLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(FONT_LABEL); l.setForeground(TEXT_GRAY);
        return l;
    }

    private JTable styledTable(DefaultTableModel model) {
        JTable t = new JTable(model);
        t.setBackground(WHITE); t.setForeground(TEXT_DARK);
        t.setRowHeight(28); t.setFont(FONT_BODY);
        t.setGridColor(GRAY_LINE); t.setShowGrid(true);
        t.getTableHeader().setFont(FONT_LABEL);
        t.getTableHeader().setBackground(GREEN_LIGHT);
        t.getTableHeader().setForeground(GREEN_DARK);
        t.setFillsViewportHeight(true);
        return t;
    }

    private JPanel quickForm(String[] labels, JTextField[] fields) {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(WHITE);
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(4, 4, 4, 4); g.gridx = 0;
        for (int i = 0; i < labels.length; i++) {
            g.gridy = i * 2;     form.add(fieldLabel(labels[i]), g);
            g.gridy = i * 2 + 1; form.add(fields[i], g);
        }
        return form;
    }

    private void logout() {
        int ok = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?",
            "Logout", JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) {
            dispose();
            new LoginFrame(dataStore).setVisible(true);
        }
    }
}
