public abstract class Service {

    // Shared fields inherited by every subclass
    protected String name;       // e.g. "Full Groom", "Wellness Check-up"
    protected String category;   // e.g. "Grooming", "Veterinary"
    protected double basePrice;  // Starting/display price

    // Constructor - called by subclasses using super(...)
    public Service(String name, String category, double basePrice) {
        this.name      = name;
        this.category  = category;
        this.basePrice = basePrice;
    }

    /**
     * ABSTRACT METHOD - every subclass must override this.
     * Each service type calculates price differently:
     */
    public abstract double calculatePrice(String petSize);

    // Default points: 1 point per P10 spent. Subclasses can override.
    public int getPointsEarned(String petSize) {
        return (int)(calculatePrice(petSize) / 10);
    }

    // Formatted line for invoices
    public String getSummary(String petSize) {
        return String.format("%-30s  P%,.2f", name, calculatePrice(petSize));
    }

    public String getName()      { return name; }
    public String getCategory()  { return category; }
    public double getBasePrice() { return basePrice; }

    @Override
    public String toString() {
        return name;
    }
}
