import java.util.ArrayList;

public class Staff {

    public static final String ROLE_VET          = "Veterinarian";
    public static final String ROLE_GROOMER      = "Groomer";
    public static final String ROLE_TRAINER      = "Trainer";
    public static final String ROLE_CAREGIVER    = "Caregiver";
    public static final String ROLE_RECEPTIONIST = "Receptionist";

    private static int counter = 1;

    private String  staffId;
    private String  name;
    private String  role;
    private String  specialization;
    private String  phone;
    private boolean isAvailable;
    private String  licenseNumber; // For vets

    // Dates this staff member is off (YYYY-MM-DD strings)
    private ArrayList<String> daysOff;

    public Staff(String name, String role, String specialization, String phone) {
        this.staffId        = "STF-" + String.format("%03d", counter++);
        this.name           = name;
        this.role           = role;
        this.specialization = specialization;
        this.phone          = phone;
        this.isAvailable    = true;
        this.daysOff        = new ArrayList<>();
    }

    // Returns true if this staff member is on duty on the given date
    public boolean isAvailableOn(String date) {
        if (!isAvailable) return false;
        return !daysOff.contains(date);
    }

    public void addDayOff(String date) { daysOff.add(date); }

    // Getters and setters
    public String  getStaffId()               { return staffId; }
    public String  getName()                  { return name; }
    public void    setName(String n)          { this.name = n; }
    public String  getRole()                  { return role; }
    public String  getSpecialization()        { return specialization; }
    public String  getPhone()                 { return phone; }
    public boolean isAvailable()              { return isAvailable; }
    public void    setAvailable(boolean a)    { this.isAvailable = a; }
    public String  getLicenseNumber()         { return licenseNumber; }
    public void    setLicenseNumber(String l) { this.licenseNumber = l; }

    @Override
    public String toString() { return name + " (" + role + ")"; }
}
