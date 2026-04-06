public class Booking {

    public static final String STATUS_PENDING   = "Pending";
    public static final String STATUS_CONFIRMED = "Confirmed";
    public static final String STATUS_DONE      = "Completed";
    public static final String STATUS_CANCELLED = "Cancelled";

    public static final String TYPE_WALK_IN     = "Walk-in";
    public static final String TYPE_APPOINTMENT = "Appointment";

    // Fee rules
    public static final double CANCELLATION_FEE = 0.20; // 20% of total amount - always applied
    public static final double RESCHEDULE_FEE   = 0.10; // 10% of total amount - always applied

    private static int counter = 1;

    private String  bookingId;
    private String  clientUsername;
    private String  petName;
    private Service service;
    private String  addOnService;
    private String  date;
    private String  time;
    private String  bookingType;
    private String  status;
    private double  totalAmount;
    private double  cancellationFee;
    private String  notes;
    private String  assignedStaff;

    public Booking(String clientUsername, String petName, Service service,
                   String date, String time, String bookingType) {
        this.bookingId       = "BK-" + String.format("%03d", counter++);
        this.clientUsername  = clientUsername;
        this.petName         = petName;
        this.service         = service;
        this.date            = date;
        this.time            = time;
        this.bookingType     = bookingType;
        this.status          = TYPE_WALK_IN.equals(bookingType)
                               ? STATUS_CONFIRMED : STATUS_PENDING;
        this.notes           = "";
    }

    public void calculateTotal(String petSize) {
        this.totalAmount = service.calculatePrice(petSize);
    }

    public void confirm()  { this.status = STATUS_CONFIRMED; }
    public void complete() { this.status = STATUS_DONE; }

    public void cancel() {
        this.status = STATUS_CANCELLED;
        if (totalAmount > 0) {
            this.cancellationFee = totalAmount * CANCELLATION_FEE;
        }
    }

    public void reschedule(String newDate, String newTime) {
        this.date   = newDate;
        this.time   = newTime;
        this.status = STATUS_PENDING;
        if (totalAmount > 0) {
            this.cancellationFee = totalAmount * RESCHEDULE_FEE;
        }
    }

    // Getters and setters
    public String  getBookingId()          { return bookingId; }
    public String  getClientUsername()     { return clientUsername; }
    public String  getPetName()            { return petName; }
    public Service getService()            { return service; }
    public String  getAddOnService()       { return addOnService; }
    public String  getDate()               { return date; }
    public String  getTime()               { return time; }
    public String  getBookingType()        { return bookingType; }
    public String  getStatus()             { return status; }
    public double  getTotalAmount()        { return totalAmount; }
    public double  getCancellationFee()    { return cancellationFee; }
    public String  getNotes()              { return notes; }
    public String  getAssignedStaff()      { return assignedStaff; }
    public void    setAddOnService(String s){ this.addOnService = s; }
    public void    setDate(String d)       { this.date = d; }
    public void    setTime(String t)       { this.time = t; }
    public void    setStatus(String s)     { this.status = s; }
    public void    setNotes(String n)      { this.notes = n; }
    public void    setAssignedStaff(String s){ this.assignedStaff = s; }

    @Override
    public String toString() {
        return bookingId + " | " + petName + " | " + service.getName()
             + " | " + date + " | " + status;
    }
}
