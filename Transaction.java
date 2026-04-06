public class Transaction {

    public static final String STATUS_PAID      = "Paid";
    public static final String STATUS_PENDING   = "Pending";
    public static final String STATUS_REFUNDED  = "Refunded";
    public static final String STATUS_CANCELLED = "Cancelled";

    public static final String PAY_CASH        = "Cash";
    public static final String PAY_GCASH       = "GCash";
    public static final String PAY_MAYA        = "Maya";
    public static final String PAY_CREDIT_CARD = "Credit Card";

    private static int counter = 1;

    private String transactionId;
    private String bookingId;
    private String clientUsername;
    private String petName;
    private double subtotal;
    private double discount;
    private double grandTotal;
    private String paymentMethod;
    private String status;
    private String date;
    private int    pointsEarned;

    public Transaction(String bookingId, String clientUsername, String petName,
                       double subtotal, double discount) {
        this.transactionId   = "TXN-" + String.format("%03d", counter++);
        this.bookingId       = bookingId;
        this.clientUsername  = clientUsername;
        this.petName         = petName;
        this.subtotal        = subtotal;
        this.discount        = discount;
        this.grandTotal      = subtotal - discount;
        this.status          = STATUS_PENDING;
        this.date            = java.time.LocalDate.now().toString();
    }

    /**
     * Generates a text invoice.
     * Displayed in the Transaction History tab.
     */
    public String generateInvoice(Client client, Pet pet, Booking booking) {
        StringBuilder sb = new StringBuilder();
        sb.append("============================================\n");
        sb.append("        PAWFECT CARE PET CENTER            \n");
        sb.append("============================================\n");
        sb.append("Invoice #:  ").append(transactionId).append("\n");
        sb.append("Date:       ").append(date).append("\n");
        sb.append("Booking #:  ").append(bookingId).append("\n");
        sb.append("--------------------------------------------\n");
        sb.append("Client:  ").append(client.getFullName()).append("\n");
        sb.append("Phone:   ").append(client.getPhone()).append("\n");
        if (pet != null)
            sb.append("Pet:     ").append(pet.getName())
              .append(" (").append(pet.getBreed()).append(")\n");
        sb.append("--------------------------------------------\n");
        sb.append("SERVICE:\n");
        sb.append("  ").append(booking.getService().getSummary(
            pet != null ? pet.getSize() : "Small")).append("\n");
        if (booking.getAddOnService() != null)
            sb.append("  Add-on: ").append(booking.getAddOnService()).append("\n");
        sb.append("--------------------------------------------\n");
        sb.append(String.format("  %-28s  P%,.2f%n", "Subtotal:", subtotal));
        if (discount > 0)
            sb.append(String.format("  %-28s -P%,.2f%n", "Discount:", discount));
        sb.append(String.format("  %-28s  P%,.2f%n", "GRAND TOTAL:", grandTotal));
        sb.append("--------------------------------------------\n");
        sb.append("Payment:   ").append(paymentMethod).append("\n");
        sb.append("Status:    ").append(status).append("\n");
        if (pointsEarned > 0)
            sb.append("Points earned: +").append(pointsEarned).append("\n");
        sb.append("============================================\n");
        sb.append("   Thank you for choosing PawfectCare!     \n");
        sb.append("============================================\n");
        return sb.toString();
    }

    // Getters and setters
    public String getTransactionId()        { return transactionId; }
    public String getBookingId()            { return bookingId; }
    public String getClientUsername()       { return clientUsername; }
    public String getPetName()              { return petName; }
    public double getSubtotal()             { return subtotal; }
    public double getDiscount()             { return discount; }
    public double getGrandTotal()           { return grandTotal; }
    public String getPaymentMethod()        { return paymentMethod; }
    public void   setPaymentMethod(String p){ this.paymentMethod = p; }
    public String getStatus()               { return status; }
    public void   setStatus(String s)       { this.status = s; }
    public String getDate()                 { return date; }
    public int    getPointsEarned()         { return pointsEarned; }
    public void   setPointsEarned(int p)    { this.pointsEarned = p; }
}
