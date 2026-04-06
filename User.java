public class User {

    protected String username;
    protected String password;
    protected String firstName;
    protected String lastName;
    protected String email;
    protected String phone;
    protected String role; // "Client" or "Admin"

    public User(String username, String password,
                String firstName, String lastName,
                String email, String phone, String role) {
        this.username  = username;
        this.password  = password;
        this.firstName = firstName;
        this.lastName  = lastName;
        this.email     = email;
        this.phone     = phone;
        this.role      = role;
    }

    public String  getFullName()          { return firstName + " " + lastName; }
    public boolean checkPassword(String p){ return this.password.equals(p); }

    // Getters and setters
    public String getUsername()         { return username; }
    public String getPassword()         { return password; }
    public void   setPassword(String p) { this.password = p; }
    public String getFirstName()        { return firstName; }
    public void   setFirstName(String f){ this.firstName = f; }
    public String getLastName()         { return lastName; }
    public void   setLastName(String l) { this.lastName = l; }
    public String getEmail()            { return email; }
    public void   setEmail(String e)    { this.email = e; }
    public String getPhone()            { return phone; }
    public void   setPhone(String p)    { this.phone = p; }
    public String getRole()             { return role; }

    @Override
    public String toString() { return getFullName() + " (@" + username + ")"; }
}
