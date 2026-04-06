import java.util.ArrayList;

public class DataStore {

    private ArrayList<Client>      clients      = new ArrayList<>();
    private ArrayList<Booking>     bookings     = new ArrayList<>();
    private ArrayList<Transaction> transactions = new ArrayList<>();
    private ArrayList<Product>     products     = new ArrayList<>();
    private ArrayList<Staff>       staffList    = new ArrayList<>();
    private Admin                  admin;


    public DataStore() {
        createAdmin();
        createStaff();
        createProducts();
        createDemoClients();
    }

    private void createAdmin() {
        admin = new Admin("admin", "admin123",
                          "Maria", "Santos",
                          "admin@pawfect.com", "09170000000", "Manager");
    }

    public Admin getAdmin() { return admin; }


    public Client loginClient(String username, String password) {
        for (Client c : clients)
            if (c.getUsername().equals(username) && c.checkPassword(password))
                return c;
        return null;
    }

    public boolean loginAdmin(String username, String password) {
        return admin.getUsername().equals(username) && admin.checkPassword(password);
    }


    public boolean addClient(Client client) {
        for (Client c : clients)
            if (c.getUsername().equalsIgnoreCase(client.getUsername()))
                return false;
        clients.add(client);
        return true;
    }

    public ArrayList<Client> getAllClients()  { return clients; }

    public Client findClient(String username) {
        for (Client c : clients)
            if (c.getUsername().equalsIgnoreCase(username)) return c;
        return null;
    }


    public void addBooking(Booking b)         { bookings.add(b); }
    public ArrayList<Booking> getAllBookings() { return bookings; }

    public ArrayList<Booking> getBookingsForClient(String username) {
        ArrayList<Booking> result = new ArrayList<>();
        for (Booking b : bookings)
            if (b.getClientUsername().equals(username)) result.add(b);
        return result;
    }

    public boolean isTimeSlotTaken(String date, String time) {
        for (Booking b : bookings)
            if (b.getDate().equals(date) && b.getTime().equals(time)
                    && !b.getStatus().equals(Booking.STATUS_CANCELLED))
                return true;
        return false;
    }

    public void autoUpdateHealthRecords(Booking booking) {
        Pet pet = null;
        Client client = findClient(booking.getClientUsername());
        if (client != null)
            for (Pet p : client.getPets())
                if (p.getName().equals(booking.getPetName())) { pet = p; break; }
        if (pet == null) return;

        String serviceName = booking.getService().getName();
        String category    = booking.getService().getCategory();
        String date        = booking.getDate();
        String staff       = booking.getAssignedStaff() != null
                             ? booking.getAssignedStaff() : "PawfectCare Staff";

        if ("Vaccination".equals(category)) {
            String nextDue = java.time.LocalDate.parse(date).plusYears(1).toString();
            pet.addVaccineRecord(new VaccineRecord(pet.getName(), serviceName,
                date, nextDue, staff, "AUTO", "Auto-recorded on booking completion."));

        } else if ("Veterinary".equals(category)) {
            pet.addMedicalRecord(new MedicalRecord(pet.getName(),
                MedicalRecord.TYPE_CHECKUP, date, staff,
                serviceName, "See vet notes.", "None",
                "Follow-up as advised by vet.", booking.getTotalAmount()));

        } else if ("Grooming".equals(category)) {
            pet.addMedicalRecord(new MedicalRecord(pet.getName(),
                MedicalRecord.TYPE_OTHER, date, staff,
                "Grooming: " + serviceName, "Service completed.",
                "None", "None", booking.getTotalAmount()));
        }
    }


    // TRANSACTION OPERATIONS

    public void addTransaction(Transaction t)           { transactions.add(t); }
    public ArrayList<Transaction> getAllTransactions()  { return transactions; }

    public ArrayList<Transaction> getTransactionsForClient(String username) {
        ArrayList<Transaction> result = new ArrayList<>();
        for (Transaction t : transactions)
            if (t.getClientUsername().equals(username)) result.add(t);
        return result;
    }

    public double getTotalRevenue() {
        double total = 0;
        for (Transaction t : transactions)
            if (Transaction.STATUS_PAID.equals(t.getStatus()))
                total += t.getGrandTotal();
        return total;
    }


    // PRODUCT OPERATIONS

    public void addProduct(Product p)         { products.add(p); }
    public ArrayList<Product> getAllProducts() { return products; }

    public ArrayList<Product> getProductsByCategory(String category) {
        ArrayList<Product> result = new ArrayList<>();
        for (Product p : products)
            if (p.getCategory().equals(category)) result.add(p);
        return result;
    }



    // STAFF OPERATIONS

    public void addStaff(Staff s)          { staffList.add(s); }
    public ArrayList<Staff> getAllStaff()  { return staffList; }

    public ArrayList<Staff> getAvailableStaff(String role, String date) {
        ArrayList<Staff> result = new ArrayList<>();
        for (Staff s : staffList)
            if (s.getRole().equals(role) && s.isAvailableOn(date))
                result.add(s);
        return result;
    }



    // MESSAGE OPERATIONS
    public void sendClientMessage(String clientUsername, String text) {
        Client c = findClient(clientUsername);
        if (c == null) return;
        String ts = now();
        c.addMessage(new ChatMessage(clientUsername, text, ts));
    }

    public void sendClinicReply(String clientUsername, String text) {
        Client c = findClient(clientUsername);
        if (c == null) return;
        String ts = now();
        c.addMessage(new ChatMessage("Clinic", text, ts));
    }

    public ArrayList<ChatMessage> getMessagesForClient(String clientUsername) {
        Client c = findClient(clientUsername);
        if (c == null) return new ArrayList<>();
        return c.getMessages();
    }

    private String now() {
        return java.time.LocalDateTime.now()
            .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }



    // STAFF SEED DATA
    private void createStaff() {
        Staff vet1 = new Staff("Dr. Reynaldo Tuden", Staff.ROLE_VET,
                               "General Practice & Surgery", "09121111111");
        vet1.setLicenseNumber("VET-PH-001");

        Staff vet2 = new Staff("Dr. Alyssa Gepana", Staff.ROLE_VET,
                               "Diagnostics & Internal Medicine", "09122222222");
        vet2.setLicenseNumber("VET-PH-002");

        Staff grm1 = new Staff("Eliakim Valdevieso", Staff.ROLE_GROOMER,
                               "Grooming - All Breeds", "09123333333");

        Staff care1 = new Staff("Shekina Miranda", Staff.ROLE_CAREGIVER,
                                "Boarding & Daycare", "09124444444");

        staffList.add(vet1);
        staffList.add(vet2);
        staffList.add(grm1);
        staffList.add(care1);
    }



    // PRODUCT SEED DATA
    private void createProducts() {
        products.add(new Product("Royal Canin Medium Adult",
            "Premium dry dog food 15kg", Product.CAT_FOOD_DOG, 2500, 20, "Royal Canin"));
        products.add(new Product("Pedigree Puppy 10kg",
            "Complete puppy nutrition", Product.CAT_FOOD_DOG, 1200, 30, "Pedigree"));
        products.add(new Product("Whiskas Tuna Adult",
            "Wet cat food 400g", Product.CAT_FOOD_CAT, 85, 50, "Whiskas"));
        products.add(new Product("Frontline Plus (Large Dog)",
            "Flea and tick treatment", Product.CAT_MEDICINE, 450, 15, "Frontline"));
        products.add(new Product("Heartgard Plus",
            "Monthly heartworm prevention", Product.CAT_MEDICINE, 380, 25, "Merial"));

        Product amox = new Product("Amoxicillin 250mg",
            "Antibiotic - prescription required", Product.CAT_PHARMACY, 280, 20, "Generic");
        amox.setRequiresPrescription(true);
        products.add(amox);

        products.add(new Product("Pet Vitamins and Minerals",
            "Daily supplement tablet", Product.CAT_SUPPLEMENTS, 220, 40, "Petneed"));
        products.add(new Product("Bioderm Dog Shampoo 500ml",
            "Anti-bacterial shampoo", Product.CAT_GROOMING, 180, 35, "Bioderm"));
        products.add(new Product("Adjustable Harness (Medium)",
            "Comfortable walking harness", Product.CAT_ACCESSORIES, 350, 20, "PetLife"));
        products.add(new Product("Kong Classic (Medium)",
            "Durable rubber chew toy", Product.CAT_TOYS, 650, 15, "Kong"));
        products.add(new Product("Chicken Jerky Treats 100g",
            "All-natural dog treats", Product.CAT_TREATS, 120, 60, "PetSnack"));

        Product freeWash = new Product("Free Bath (Small)",
            "Redeem with 500 reward points", Product.CAT_GROOMING, 0, 999, "PawfectCare");
        freeWash.setRedeemable(true);
        freeWash.setPointsCost(500);
        products.add(freeWash);
    }


    // CLIENT & DEMO SEED DATA

    private void createDemoClients() {

        // ---- Client 1: Chriselle ----
        Client chriselle = new Client("chriselle", "pass123",
                                      "Chriselle Kim", "Dela Pena",
                                      "chriselle@email.com", "09171112222");
        chriselle.addPoints(420);

        Pet narco = new Pet("Narco", Pet.SPECIES_DOG, "Labrador",
                            "Male", 30.0, "2020-03-12", "chriselle");
        narco.addVaccineRecord(new VaccineRecord("Narco", "Anti-Rabies",
            "2024-05-10", "2025-05-10", "Dr. Reynaldo Tuden", "RAB-001", "No reactions"));
        narco.addVaccineRecord(new VaccineRecord("Narco", "DHPP (5-in-1)",
            "2024-05-10", "2025-05-10", "Dr. Reynaldo Tuden", "DHPP-002", ""));
        narco.addMedicalRecord(new MedicalRecord("Narco",
            MedicalRecord.TYPE_CHECKUP, "2024-10-20", "Dr. Reynaldo Tuden",
            "Wellness Check-up", "Healthy. Weight slightly above average.",
            "None", "Diet adjustment recommended.", 350));

        Pet kent = new Pet("Kent", Pet.SPECIES_DOG, "Shih Tzu",
                           "Male", 5.5, "2022-07-04", "chriselle");
        kent.addVaccineRecord(new VaccineRecord("Kent", "Anti-Rabies",
            "2024-07-04", "2025-07-04", "Dr. Alyssa Gepana", "RAB-003", ""));

        Pet marcus = new Pet("Marcus", Pet.SPECIES_CAT, "Persian",
                             "Male", 4.2, "2023-01-18", "chriselle");

        chriselle.addPet(narco);
        chriselle.addPet(kent);
        chriselle.addPet(marcus);
        clients.add(chriselle);

        // ---- Client 2: Markh ----
        Client markh = new Client("markh", "pass123",
                                  "Markh", "Jamandre",
                                  "markh@email.com", "09183334444");
        markh.addPoints(180);

        Pet gip = new Pet("Gip", Pet.SPECIES_DOG, "Aspin",
                          "Male", 8.0, "2021-11-30", "markh");
        gip.addVaccineRecord(new VaccineRecord("Gip", "Anti-Rabies",
            "2024-11-30", "2025-11-30", "Dr. Alyssa Gepana", "RAB-004", ""));
        gip.addMedicalRecord(new MedicalRecord("Gip",
            MedicalRecord.TYPE_TREATMENT, "2024-12-05", "Dr. Alyssa Gepana",
            "Ear Treatment", "Ear mites detected. Cleaned and treated.",
            "Otodex drops - 7 days", "Follow-up in 2 weeks.", 300));

        Pet nix = new Pet("Nix", Pet.SPECIES_DOG, "Aspin",
                          "Female", 6.5, "2022-04-14", "markh");

        markh.addPet(gip);
        markh.addPet(nix);
        clients.add(markh);

        // ---- Sample bookings ----
        Booking b1 = new Booking("chriselle", "Narco",
            new GroomingService(GroomingService.FULL_GROOM, false),
            "2025-08-15", "10:00", Booking.TYPE_APPOINTMENT);
        b1.calculateTotal(narco.getSize());
        b1.setAssignedStaff("Eliakim Valdevieso");
        b1.confirm();
        bookings.add(b1);
        chriselle.addBooking(b1);

        Booking b2 = new Booking("chriselle", "Kent",
            new VetService(VetService.WELLNESS_CHECKUP),
            "2025-07-28", "14:00", Booking.TYPE_WALK_IN);
        b2.calculateTotal(kent.getSize());
        b2.setAssignedStaff("Dr. Reynaldo Tuden");
        b2.complete();
        bookings.add(b2);
        chriselle.addBooking(b2);

        Booking b3 = new Booking("markh", "Gip",
            new VaccineService(VaccineService.ANTI_RABIES),
            "2025-08-01", "09:00", Booking.TYPE_APPOINTMENT);
        b3.calculateTotal(gip.getSize());
        b3.setAssignedStaff("Dr. Alyssa Gepana");
        b3.confirm();
        bookings.add(b3);
        markh.addBooking(b3);

        // ---- Sample transaction ----
        Transaction t1 = new Transaction(b2.getBookingId(), "chriselle",
            "Kent", b2.getTotalAmount(), 0);
        t1.setPaymentMethod(Transaction.PAY_CASH);
        t1.setStatus(Transaction.STATUS_PAID);
        t1.setPointsEarned(35);
        transactions.add(t1);
        chriselle.addTransaction(t1);
        chriselle.addPoints(35);

        // ---- Demo messages stored in each client's own list ----
        chriselle.addMessage(new ChatMessage("chriselle",
            "Test Message 1.",
            "2025-08-10 09:00"));
        chriselle.addMessage(new ChatMessage("Clinic",
            "Test Reply 1",
            "2025-08-10 09:05"));
        chriselle.addMessage(new ChatMessage("chriselle",
            "test againsz",
            "2025-08-10 09:08"));
        chriselle.addMessage(new ChatMessage("Clinic",
            "okaysz",
            "2025-08-10 09:10"));

        markh.addMessage(new ChatMessage("markh",
            "Test Msg 2",
            "2025-07-30 08:30"));
        markh.addMessage(new ChatMessage("Clinic",
            "Test Rep 2",
            "2025-07-30 08:35"));
        markh.addMessage(new ChatMessage("markh",
            "testsz",
            "2025-07-30 08:37"));
    }
}
