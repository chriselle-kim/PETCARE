public class Admin extends User {

    private String staffRole;

    public Admin(String username, String password,
                 String firstName, String lastName,
                 String email, String phone, String staffRole) {
        super(username, password, firstName, lastName, email, phone, "Admin");
        this.staffRole = staffRole;
    }

    public String getStaffRole(){
        return staffRole;
    }

    public void setStaffRole(String r) {
        this.staffRole = r;
    }

    @Override
    public String toString() {
        return getFullName() + " [" + staffRole + "]";
    }
}
