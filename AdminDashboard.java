import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

// Main window for the admin user.

public class AdminDashboard extends JFrame {

    private Admin     admin;
    private DataStore dataStore;
    private JPanel    contentArea;
    private JButton   activeNavBtn;

    static final Color GREEN       = new Color(0x1B5E20);
    static final Color GREEN_MID   = new Color(0x2E7D32);
    static final Color GREEN_LIGHT = new Color(0xE8F5E9);
    static final Color BG          = new Color(0xF5F5F5);
    static final Color WHITE       = Color.WHITE;
    static final Color GRAY_LINE   = new Color(0xDDDDDD);
    static final Color TEXT_DARK   = new Color(0x212121);
    static final Color TEXT_GRAY   = new Color(0x757575);
    static final Font  FONT_TITLE  = new Font("Arial", Font.BOLD, 20);
    static final Font  FONT_SUB    = new Font("Arial", Font.BOLD, 14);
    static final Font  FONT_BODY   = new Font("Arial", Font.PLAIN, 13);
    static final Font  FONT_SMALL  = new Font("Arial", Font.PLAIN, 11);
    static final Font  FONT_LABEL  = new Font("Arial", Font.BOLD, 11);

    public AdminDashboard(Admin admin, DataStore dataStore) {
        this.admin     = admin;
        this.dataStore = dataStore;
        setTitle("PawfectCare - Admin Panel");
        setSize(1020, 680);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(860, 560));
        buildUI();
        showDashboard();
    }

    private void buildUI() {
        setLayout(new BorderLayout());

        // Top bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(GREEN);
        topBar.setPreferredSize(new Dimension(0, 52));
        topBar.setBorder(BorderFactory.createEmptyBorder(0, 18, 0, 18));

        JLabel logo = new JLabel("PawfectCare  |  Admin Panel");
        logo.setFont(new Font("Arial", Font.BOLD, 17));
        logo.setForeground(WHITE);

        JLabel userLbl = new JLabel(admin.getFullName() + "  (" + admin.getStaffRole() + ")");
        userLbl.setFont(FONT_BODY);
        userLbl.setForeground(new Color(0xA5D6A7));

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(FONT_SMALL);
        logoutBtn.setForeground(WHITE);
        logoutBtn.setBackground(GREEN_MID);
        logoutBtn.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        logoutBtn.setFocusPainted(false);
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutBtn.addActionListener(e -> logout());

        JPanel rightTop = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 11));
        rightTop.setOpaque(false);
        rightTop.add(userLbl); rightTop.add(logoutBtn);
        topBar.add(logo, BorderLayout.WEST);
        topBar.add(rightTop, BorderLayout.EAST);

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(GREEN);
        sidebar.setPreferredSize(new Dimension(185, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        String[] navItems = {"Dashboard","Clients","All Bookings","All Pets",
                             "Transactions","Staff","Products","Messages","Reports"};
        for (String item : navItems) {
            JButton btn = navBtn(item);
            sidebar.add(btn);
        }
        sidebar.add(Box.createVerticalGlue());

        contentArea = new JPanel(new BorderLayout());
        contentArea.setBackground(BG);

        add(topBar, BorderLayout.NORTH);
        add(sidebar, BorderLayout.WEST);
        add(contentArea, BorderLayout.CENTER);
    }

    private JButton navBtn(String label) {
        JButton btn = new JButton(label) {
            @Override protected void paintComponent(Graphics g) {
                if (this == activeNavBtn) g.setColor(GREEN_MID);
                else if (getModel().isRollover()) g.setColor(new Color(0x2E7D32));
                else g.setColor(GREEN);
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
        btn.setMaximumSize(new Dimension(185, 42));
        btn.setPreferredSize(new Dimension(185, 42));
        btn.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> {
            activeNavBtn = btn; btn.repaint();
            switch (label) {
                case "Dashboard"   -> showDashboard();
                case "Clients"     -> showClients();
                case "All Bookings"-> showBookings();
                case "All Pets"    -> showPets();
                case "Transactions"-> showTransactions();
                case "Staff"       -> showStaff();
                case "Products"    -> showProducts();
                case "Messages"    -> showMessages();
                case "Reports"     -> showReports();
            }
        });
        return btn;
    }

    private void show(JPanel panel) {
        contentArea.removeAll();
        contentArea.add(panel, BorderLayout.CENTER);
        contentArea.revalidate();
        contentArea.repaint();
    }

    private void showDashboard()  { show(buildDashboard()); }
    private void showClients()    { show(buildClients()); }
    private void showBookings()   { show(buildBookings()); }
    private void showPets()       { show(buildPets()); }
    private void showTransactions(){ show(buildTransactions()); }
    private void showStaff()      { show(buildStaff()); }
    private void showProducts()   { show(buildProducts()); }
    private void showMessages()   { show(buildMessages()); }
    private void showReports()    { show(buildReports()); }


    // DASHBOARD
    private JPanel buildDashboard() {
        JPanel root = scrollPane();
        root.add(hdrRow("Dashboard"));
        root.add(gap(18));

        // Stat cards row
        JPanel stats = new JPanel(new GridLayout(1, 4, 12, 0));
        stats.setOpaque(false);
        stats.setAlignmentX(Component.LEFT_ALIGNMENT);
        stats.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        int totalPets = dataStore.getAllClients().stream().mapToInt(c -> c.getPets().size()).sum();
        long pending  = dataStore.getAllBookings().stream()
            .filter(b -> Booking.STATUS_CONFIRMED.equals(b.getStatus())
                      || Booking.STATUS_PENDING.equals(b.getStatus())).count();

        stats.add(statCard("Clients",  "" + dataStore.getAllClients().size()));
        stats.add(statCard("Pets",     "" + totalPets));
        stats.add(statCard("Bookings", "" + dataStore.getAllBookings().size()));
        stats.add(statCard("Revenue",  "P" + String.format("%,.0f", dataStore.getTotalRevenue())));
        root.add(stats);
        root.add(gap(22));

        addSectionTitle(root, "Recent Bookings");
        root.add(gap(8));

        ArrayList<Booking> all = dataStore.getAllBookings();
        int start = Math.max(0, all.size() - 6);
        for (int i = all.size() - 1; i >= start; i--) {
            Booking b = all.get(i);
            Client  c = dataStore.findClient(b.getClientUsername());
            JPanel row = new JPanel(new BorderLayout(12, 0));
            row.setBackground(WHITE);
            row.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(GRAY_LINE, 1, true),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));
            row.setAlignmentX(Component.LEFT_ALIGNMENT);
            row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 52));

            JLabel info = new JLabel(b.getBookingId() + "  |  "
                + (c != null ? c.getFullName() : b.getClientUsername())
                + "  |  " + b.getPetName()
                + "  |  " + b.getService().getName()
                + "  |  " + b.getDate());
            info.setFont(FONT_BODY); info.setForeground(TEXT_DARK);

            JLabel status = new JLabel(b.getStatus());
            status.setFont(FONT_LABEL);
            status.setForeground(statusColor(b.getStatus()));

            row.add(info, BorderLayout.CENTER);
            row.add(status, BorderLayout.EAST);
            root.add(row);
            root.add(gap(5));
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
        val.setForeground(GREEN_MID);
        JLabel lbl = new JLabel(label);
        lbl.setFont(FONT_SMALL); lbl.setForeground(TEXT_GRAY);
        card.add(val); card.add(lbl);
        return card;
    }


    // CLIENTS
    private JPanel buildClients() {
        JPanel root = scrollPane();
        root.add(hdrRow("Clients"));
        root.add(gap(15));

        String[] cols = {"Username","Full Name","Email","Phone","Pets","Bookings","Points"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        for (Client c : dataStore.getAllClients())
            model.addRow(new Object[]{c.getUsername(), c.getFullName(),
                c.getEmail(), c.getPhone(), c.getPetCount(),
                c.getBookings().size(), c.getRewardPoints()});

        JScrollPane sp = new JScrollPane(styledTable(model));
        sp.setAlignmentX(Component.LEFT_ALIGNMENT);
        sp.setBorder(new LineBorder(GRAY_LINE, 1));
        root.add(sp);
        root.add(Box.createVerticalGlue());
        return wrap(root);
    }


    // ALL BOOKINGS
    private JPanel buildBookings() {
        JPanel root = scrollPane();
        root.add(hdrRow("All Bookings"));
        root.add(gap(15));

        String[] cols = {"ID","Client","Pet","Service","Date","Time","Type","Staff","Status","Total"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        ArrayList<Booking> all = dataStore.getAllBookings();
        for (Booking b : all)
            model.addRow(new Object[]{b.getBookingId(),
                b.getClientUsername(), b.getPetName(),
                b.getService().getName(), b.getDate(), b.getTime(),
                b.getBookingType(),
                b.getAssignedStaff() != null ? b.getAssignedStaff() : "--",
                b.getStatus(), "P" + String.format("%,.2f", b.getTotalAmount())});

        JTable table = styledTable(model);

        JButton updateBtn = greenBtn("Update Status");
        updateBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Select a booking first."); return; }
            Booking b = all.get(row);
            JComboBox<String> sc = new JComboBox<>(new String[]{
                Booking.STATUS_PENDING, Booking.STATUS_CONFIRMED,
                Booking.STATUS_DONE, Booking.STATUS_CANCELLED});
            sc.setBackground(WHITE); sc.setForeground(Color.BLACK);
            sc.setSelectedItem(b.getStatus());
            int res = JOptionPane.showConfirmDialog(this, sc,
                "Change status for " + b.getBookingId() + ":",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (res == JOptionPane.OK_OPTION) {
                b.setStatus((String) sc.getSelectedItem());
                model.setValueAt(b.getStatus(), row, 8);
                if (Booking.STATUS_DONE.equals(b.getStatus())) {
                    JComboBox<String> payC = new JComboBox<>(new String[]{
                        Transaction.PAY_CASH, Transaction.PAY_GCASH,
                        Transaction.PAY_MAYA, Transaction.PAY_CREDIT_CARD});
                    payC.setBackground(WHITE); payC.setForeground(Color.BLACK);
                    int payRes = JOptionPane.showConfirmDialog(this, payC,
                        "Select payment method:", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
                    if (payRes == JOptionPane.OK_OPTION) {
                        Transaction txn = new Transaction(b.getBookingId(),
                            b.getClientUsername(), b.getPetName(), b.getTotalAmount(), 0);
                        txn.setPaymentMethod((String) payC.getSelectedItem());
                        txn.setStatus(Transaction.STATUS_PAID);
                        int pts = b.getService().getPointsEarned(b.getPetName());
                        txn.setPointsEarned(pts);
                        dataStore.addTransaction(txn);
                        Client c = dataStore.findClient(b.getClientUsername());
                        if (c != null) { c.addPoints(pts); c.addTransaction(txn); }
                        dataStore.autoUpdateHealthRecords(b);
                        JOptionPane.showMessageDialog(this,
                            "Transaction recorded.\nPoints awarded: +" + pts
                            + "\nHealth records updated automatically.");
                    }
                }
            }
        });

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        btns.setOpaque(false); btns.add(updateBtn);
        JScrollPane sp = new JScrollPane(table);
        sp.setAlignmentX(Component.LEFT_ALIGNMENT);
        sp.setBorder(new LineBorder(GRAY_LINE, 1));
        root.add(sp); root.add(gap(8)); root.add(btns);
        root.add(Box.createVerticalGlue());
        return wrap(root);
    }


    // ALL PETS
    private JPanel buildPets() {
        JPanel root = scrollPane();
        root.add(hdrRow("All Pets"));
        root.add(gap(15));

        String[] cols = {"Name","Species","Breed","Size","Weight","Owner","Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        for (Client c : dataStore.getAllClients())
            for (Pet p : c.getPets())
                model.addRow(new Object[]{p.getName(), p.getSpecies(), p.getBreed(),
                    p.getSize(), p.getWeight() + " kg",
                    c.getFullName(), p.isAngel() ? "Angel" : "Active"});

        JScrollPane sp = new JScrollPane(styledTable(model));
        sp.setAlignmentX(Component.LEFT_ALIGNMENT);
        sp.setBorder(new LineBorder(GRAY_LINE, 1));
        root.add(sp);
        root.add(Box.createVerticalGlue());
        return wrap(root);
    }


    // TRANSACTIONS
    private JPanel buildTransactions() {
        JPanel root = scrollPane();
        root.add(hdrRow("Transactions"));
        root.add(gap(15));

        String[] cols = {"Transaction ID","Booking ID","Client","Pet","Date","Total","Payment","Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        for (Transaction t : dataStore.getAllTransactions()) {
            Client c = dataStore.findClient(t.getClientUsername());
            model.addRow(new Object[]{t.getTransactionId(), t.getBookingId(),
                c != null ? c.getFullName() : t.getClientUsername(),
                t.getPetName(), t.getDate(),
                "P" + String.format("%,.2f", t.getGrandTotal()),
                t.getPaymentMethod(), t.getStatus()});
        }

        JScrollPane sp = new JScrollPane(styledTable(model));
        sp.setAlignmentX(Component.LEFT_ALIGNMENT);
        sp.setBorder(new LineBorder(GRAY_LINE, 1));
        root.add(sp);
        root.add(Box.createVerticalGlue());
        return wrap(root);
    }


    // STAFF
    private JPanel buildStaff() {
        JPanel root = scrollPane();
        JPanel hdr = hdrRow("Staff Management");
        JButton addBtn = greenBtn("+ Add Staff");
        addBtn.addActionListener(e -> openAddStaff());
        hdr.add(addBtn, BorderLayout.EAST);
        root.add(hdr);
        root.add(gap(15));

        String[] cols = {"ID","Name","Role","Specialization","Phone","Available","License"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        for (Staff s : dataStore.getAllStaff())
            model.addRow(new Object[]{s.getStaffId(), s.getName(), s.getRole(),
                s.getSpecialization(), s.getPhone(),
                s.isAvailable() ? "Yes" : "No",
                s.getLicenseNumber() != null ? s.getLicenseNumber() : "--"});

        JScrollPane sp = new JScrollPane(styledTable(model));
        sp.setAlignmentX(Component.LEFT_ALIGNMENT);
        sp.setBorder(new LineBorder(GRAY_LINE, 1));
        root.add(sp);
        root.add(Box.createVerticalGlue());
        return wrap(root);
    }

    private void openAddStaff() {
        JComboBox<String> roleC = new JComboBox<>(new String[]{
            Staff.ROLE_VET, Staff.ROLE_GROOMER, Staff.ROLE_TRAINER,
            Staff.ROLE_CAREGIVER, Staff.ROLE_RECEPTIONIST});
        roleC.setBackground(WHITE); roleC.setForeground(Color.BLACK); roleC.setFont(FONT_BODY);

        JTextField nameF  = formField(""); JTextField specF = formField("");
        JTextField phoneF = formField(""); JTextField licF  = formField("");

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(WHITE);
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL; g.insets = new Insets(4, 4, 4, 4); g.gridx = 0;
        g.gridy = 0; form.add(fieldLabel("Role:"), g);
        g.gridy = 1; form.add(roleC, g);
        g.gridy = 2; form.add(fieldLabel("Full Name:"), g);
        g.gridy = 3; form.add(nameF, g);
        g.gridy = 4; form.add(fieldLabel("Specialization:"), g);
        g.gridy = 5; form.add(specF, g);
        g.gridy = 6; form.add(fieldLabel("Phone:"), g);
        g.gridy = 7; form.add(phoneF, g);
        g.gridy = 8; form.add(fieldLabel("License No. (for vets):"), g);
        g.gridy = 9; form.add(licF, g);

        int res = JOptionPane.showConfirmDialog(this, form,
            "Add New Staff Member", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (res == JOptionPane.OK_OPTION && !nameF.getText().trim().isEmpty()) {
            Staff s = new Staff(nameF.getText().trim(),
                (String) roleC.getSelectedItem(),
                specF.getText().trim(), phoneF.getText().trim());
            if (!licF.getText().trim().isEmpty()) s.setLicenseNumber(licF.getText().trim());
            dataStore.addStaff(s);
            showStaff();
        }
    }


    // PRODUCTS
    private JPanel buildProducts() {
        JPanel root = scrollPane();
        JPanel hdr = hdrRow("Products & Inventory");
        JButton addBtn = greenBtn("+ Add Product");
        addBtn.addActionListener(e -> openAddProduct());
        hdr.add(addBtn, BorderLayout.EAST);
        root.add(hdr);
        root.add(gap(15));

        String[] cols = {"ID","Name","Category","Brand","Price","Stock","Rx?","Redeemable"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        ArrayList<Product> prods = dataStore.getAllProducts();
        for (Product p : prods)
            model.addRow(new Object[]{p.getProductId(), p.getName(), p.getCategory(),
                p.getBrand(), "P" + String.format("%,.2f", p.getPrice()), p.getStock(),
                p.requiresPrescription() ? "Yes" : "--",
                p.isRedeemable() ? p.getPointsCost() + " pts" : "--"});

        JTable table = styledTable(model);
        JButton restockBtn = outlineBtn("Update Stock");
        restockBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Select a product first."); return; }
            Product p = prods.get(row);
            String input = JOptionPane.showInputDialog(this,
                "Current stock: " + p.getStock() + "\nEnter quantity to ADD:");
            if (input != null && !input.trim().isEmpty()) {
                try { p.restock(Integer.parseInt(input.trim())); model.setValueAt(p.getStock(), row, 5); }
                catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Enter a valid number."); }
            }
        });

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        btns.setOpaque(false); btns.add(restockBtn);
        JScrollPane sp = new JScrollPane(table);
        sp.setAlignmentX(Component.LEFT_ALIGNMENT);
        sp.setBorder(new LineBorder(GRAY_LINE, 1));
        root.add(sp); root.add(gap(8)); root.add(btns);
        root.add(Box.createVerticalGlue());
        return wrap(root);
    }

    private void openAddProduct() {
        String[] cats = {Product.CAT_FOOD_DOG, Product.CAT_FOOD_CAT, Product.CAT_FOOD_OTHER,
            Product.CAT_MEDICINE, Product.CAT_SUPPLEMENTS, Product.CAT_GROOMING,
            Product.CAT_ACCESSORIES, Product.CAT_TOYS, Product.CAT_TREATS, Product.CAT_PHARMACY};
        JComboBox<String> catC = new JComboBox<>(cats);
        catC.setBackground(WHITE); catC.setForeground(Color.BLACK); catC.setFont(FONT_BODY);

        JTextField nameF  = formField(""); JTextField brandF = formField("");
        JTextField priceF = formField(""); JTextField stockF = formField("");
        JCheckBox rxCB = new JCheckBox("Requires Prescription");
        rxCB.setBackground(WHITE); rxCB.setFont(FONT_BODY);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(WHITE);
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL; g.insets = new Insets(4,4,4,4); g.gridx = 0;
        Object[][] rows = {{"Name:", nameF},{"Brand:", brandF},{"Category:", catC},{"Price:", priceF},{"Stock:", stockF}};
        for (int i = 0; i < rows.length; i++) {
            g.gridy = i * 2;     form.add(fieldLabel((String) rows[i][0]), g);
            g.gridy = i * 2 + 1; form.add((JComponent) rows[i][1], g);
        }
        g.gridy = 10; form.add(rxCB, g);

        int res = JOptionPane.showConfirmDialog(this, form,
            "Add New Product", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (res == JOptionPane.OK_OPTION) {
            try {
                double price = Double.parseDouble(priceF.getText().trim());
                int    stock = Integer.parseInt(stockF.getText().trim());
                Product p = new Product(nameF.getText().trim(), "",
                    (String) catC.getSelectedItem(), price, stock, brandF.getText().trim());
                p.setRequiresPrescription(rxCB.isSelected());
                dataStore.addProduct(p);
                showProducts();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Price and stock must be numbers.");
            }
        }
    }


    // MESSAGES
    private JPanel buildMessages() {
        JPanel root = new JPanel(new BorderLayout(12, 0));
        root.setBackground(BG);
        root.setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));

        // Left: client list
        JPanel left = new JPanel(new BorderLayout(0, 8));
        left.setBackground(BG);
        left.setPreferredSize(new Dimension(220, 0));

        JLabel clientsTitle = new JLabel("Clients");
        clientsTitle.setFont(FONT_SUB); clientsTitle.setForeground(TEXT_DARK);

        DefaultListModel<String> listModel = new DefaultListModel<>();
        for (Client c : dataStore.getAllClients())
            listModel.addElement(c.getFullName());
        JList<String> clientList = new JList<>(listModel);
        clientList.setBackground(WHITE);
        clientList.setForeground(TEXT_DARK);
        clientList.setFont(FONT_BODY);
        clientList.setSelectionBackground(GREEN_LIGHT);
        clientList.setSelectionForeground(TEXT_DARK);
        clientList.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
        JScrollPane listScroll = new JScrollPane(clientList);
        listScroll.setBorder(new LineBorder(GRAY_LINE, 1));

        left.add(clientsTitle, BorderLayout.NORTH);
        left.add(listScroll, BorderLayout.CENTER);

        // Right: chat area for selected client
        JPanel right = new JPanel(new BorderLayout(0, 8));
        right.setBackground(BG);

        JLabel chatTitle = new JLabel("Select a client to view messages");
        chatTitle.setFont(FONT_SUB); chatTitle.setForeground(TEXT_DARK);

        JTextArea chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setBackground(WHITE); chatArea.setForeground(TEXT_DARK);
        chatArea.setFont(FONT_BODY);
        chatArea.setLineWrap(true); chatArea.setWrapStyleWord(true);
        chatArea.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        JScrollPane chatScroll = new JScrollPane(chatArea);
        chatScroll.setBorder(new LineBorder(GRAY_LINE, 1));

        JTextField msgField = new JTextField();
        msgField.setFont(FONT_BODY); msgField.setBackground(WHITE); msgField.setForeground(Color.BLACK);
        msgField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(GRAY_LINE, 1, true),
            BorderFactory.createEmptyBorder(6, 8, 6, 8)));
        msgField.setEnabled(false);

        JButton sendBtn = greenBtn("Reply");
        sendBtn.setEnabled(false);

        JPanel inputRow = new JPanel(new BorderLayout(8, 0));
        inputRow.setBackground(BG);
        inputRow.add(msgField, BorderLayout.CENTER);
        inputRow.add(sendBtn, BorderLayout.EAST);

        right.add(chatTitle, BorderLayout.NORTH);
        right.add(chatScroll, BorderLayout.CENTER);
        right.add(inputRow, BorderLayout.SOUTH);

        // When a client is selected from the list, load their messages
        ArrayList<Client> clientRefs = new ArrayList<>(dataStore.getAllClients());
        clientList.addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            int idx = clientList.getSelectedIndex();
            if (idx < 0) return;
            Client selected = clientRefs.get(idx);
            chatTitle.setText("Messages with " + selected.getFullName());

            // Load this client's messages from their own ArrayList
            ArrayList<ChatMessage> msgs = dataStore.getMessagesForClient(selected.getUsername());
            StringBuilder sb = new StringBuilder();
            for (ChatMessage m : msgs)
                sb.append(m.getDisplayText()).append("\n\n");
            chatArea.setText(sb.toString());
            chatArea.setCaretPosition(chatArea.getDocument().getLength());

            msgField.setEnabled(true);
            sendBtn.setEnabled(true);

            // Send reply: saves to the selected client's own ArrayList
            ActionListener[] existing = sendBtn.getActionListeners();
            for (ActionListener al : existing) sendBtn.removeActionListener(al);

            Runnable send = () -> {
                String text = msgField.getText().trim();
                if (text.isEmpty()) return;
                // Save clinic reply to this client's own message list
                dataStore.sendClinicReply(selected.getUsername(), text);
                String ts = java.time.LocalDateTime.now()
                    .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
                chatArea.append("[" + ts + "] Clinic:\n  " + text + "\n\n");
                chatArea.setCaretPosition(chatArea.getDocument().getLength());
                msgField.setText("");
            };
            sendBtn.addActionListener(ev -> send.run());
            msgField.addActionListener(ev -> send.run());
        });

        root.add(left, BorderLayout.WEST);
        root.add(right, BorderLayout.CENTER);
        return root;
    }


    // REPORTS
    private JPanel buildReports() {
        JPanel root = scrollPane();
        root.add(hdrRow("Reports"));
        root.add(gap(15));

        addSectionTitle(root, "Revenue");
        root.add(gap(6));
        statRow(root, "Total Revenue (paid):", "P" + String.format("%,.2f", dataStore.getTotalRevenue()));
        statRow(root, "Total Transactions:", "" + dataStore.getAllTransactions().size());
        long paid = dataStore.getAllTransactions().stream()
            .filter(t -> Transaction.STATUS_PAID.equals(t.getStatus())).count();
        statRow(root, "Paid Transactions:", "" + paid);
        root.add(gap(18));

        addSectionTitle(root, "Bookings");
        root.add(gap(6));
        ArrayList<Booking> all = dataStore.getAllBookings();
        statRow(root, "Total Bookings:", "" + all.size());
        statRow(root, "Confirmed:",  "" + all.stream().filter(b -> Booking.STATUS_CONFIRMED.equals(b.getStatus())).count());
        statRow(root, "Completed:",  "" + all.stream().filter(b -> Booking.STATUS_DONE.equals(b.getStatus())).count());
        statRow(root, "Cancelled:",  "" + all.stream().filter(b -> Booking.STATUS_CANCELLED.equals(b.getStatus())).count());
        statRow(root, "Walk-ins:",   "" + all.stream().filter(b -> Booking.TYPE_WALK_IN.equals(b.getBookingType())).count());
        statRow(root, "Appointments:","" + all.stream().filter(b -> Booking.TYPE_APPOINTMENT.equals(b.getBookingType())).count());
        root.add(gap(18));

        addSectionTitle(root, "Clients and Pets");
        root.add(gap(6));
        long active = dataStore.getAllClients().stream().flatMap(c -> c.getPets().stream()).filter(p -> !p.isAngel()).count();
        long angel  = dataStore.getAllClients().stream().flatMap(c -> c.getPets().stream()).filter(Pet::isAngel).count();
        statRow(root, "Total Clients:", "" + dataStore.getAllClients().size());
        statRow(root, "Active Pets:",   "" + active);
        statRow(root, "Angel Pets:",    "" + angel);
        root.add(gap(18));

        addSectionTitle(root, "Staff");
        root.add(gap(6));
        for (Staff s : dataStore.getAllStaff())
            statRow(root, "  " + s.getRole() + ":", s.getName()
                + (s.isAvailable() ? " (Available)" : " (Unavailable)"));

        root.add(Box.createVerticalGlue());
        return wrap(root);
    }

    private void statRow(JPanel panel, String label, String value) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 2));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(500, 26));
        JLabel lbl = new JLabel(label); lbl.setFont(FONT_BODY); lbl.setForeground(TEXT_GRAY);
        lbl.setPreferredSize(new Dimension(240, 22));
        JLabel val = new JLabel(value); val.setFont(FONT_SUB); val.setForeground(TEXT_DARK);
        row.add(lbl); row.add(val);
        panel.add(row);
    }


    // HELPERS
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

    private Box.Filler gap(int h) {
        return (Box.Filler) Box.createVerticalStrut(h);
    }

    private JButton greenBtn(String text) {
        JButton b = new JButton(text);
        b.setFont(FONT_BODY); b.setBackground(GREEN_MID); b.setForeground(WHITE);
        b.setFocusPainted(false); b.setBorderPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(7, 16, 7, 16));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private JButton outlineBtn(String text) {
        JButton b = new JButton(text);
        b.setFont(FONT_BODY); b.setBackground(WHITE); b.setForeground(GREEN);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(GREEN_MID, 1, true),
            BorderFactory.createEmptyBorder(5, 14, 5, 14)));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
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
        t.getTableHeader().setForeground(GREEN);
        t.setFillsViewportHeight(true);
        return t;
    }

    private Color statusColor(String status) {
        return switch (status) {
            case Booking.STATUS_CONFIRMED -> new Color(0x2E7D32);
            case Booking.STATUS_DONE      -> new Color(0x1565C0);
            case Booking.STATUS_CANCELLED -> new Color(0xC62828);
            default                       -> TEXT_GRAY;
        };
    }

    private void logout() {
        int ok = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to logout?", "Logout", JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) {
            dispose();
            new LoginFrame(dataStore).setVisible(true);
        }
    }
}
