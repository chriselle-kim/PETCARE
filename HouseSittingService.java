public class HouseSittingService extends Service {

    private int numberOfDays;

    public HouseSittingService(int days) {
        super("House Sitting (" + days + " day" + (days > 1 ? "s" : "") + ")",
              "House Sitting", 800);
        this.numberOfDays = days;
    }

    @Override
    public double calculatePrice(String petSize) {
        return 800.0 * numberOfDays; // Flat per day, size does not matter
    }

    public int getNumberOfDays() { return numberOfDays; }
}
