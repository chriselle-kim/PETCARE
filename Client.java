import java.util.ArrayList;

public class Client extends User {
    private ArrayList<Pet>         pets;
    private ArrayList<Booking>     bookings;
    private ArrayList<Transaction> transactions;
    private ArrayList<ChatMessage> messages; // This client's chat history with the clinic
    private int                    rewardPoints;

    public Client(String username, String password,
                  String firstName, String lastName,
                  String email, String phone) {
        super(username, password, firstName, lastName, email, phone, "Client");
        this.pets         = new ArrayList<>();
        this.bookings     = new ArrayList<>();
        this.transactions = new ArrayList<>();
        this.messages     = new ArrayList<>();
        this.rewardPoints = 0;
    }

    // Pet management
    public void addPet(Pet p)               { pets.add(p); }
    public ArrayList<Pet> getPets()         { return pets; }
    public int getPetCount()                { return pets.size(); }

    // Returns only active (non-angel) pets
    public ArrayList<Pet> getActivePets() {
        ArrayList<Pet> active = new ArrayList<>();
        for (Pet p : pets) if (!p.isAngel()) active.add(p);
        return active;
    }

    // Bookings
    public void addBooking(Booking b)            { bookings.add(b); }
    public ArrayList<Booking> getBookings()      { return bookings; }

    // Transactions
    public void addTransaction(Transaction t)       { transactions.add(t); }
    public ArrayList<Transaction> getTransactions() { return transactions; }

    // Messages - each client stores their own conversation with the clinic
    public void addMessage(ChatMessage msg)         { messages.add(msg); }
    public ArrayList<ChatMessage> getMessages()     { return messages; }

    // Reward points
    public void    addPoints(int pts)    { rewardPoints += pts; }
    public boolean redeemPoints(int pts) {
        if (rewardPoints < pts) return false;
        rewardPoints -= pts;
        return true;
    }
    public int getRewardPoints() { return rewardPoints; }

    @Override
    public String toString() {
        return getFullName() + " - " + rewardPoints + " pts";
    }
}
