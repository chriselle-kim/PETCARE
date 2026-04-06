public class PetSittingService extends Service {

    private int numberOfDays;

    public PetSittingService(int days) {
        super("Pet Sitting (" + days + " day" + (days > 1 ? "s" : "") + ")",
              "Pet Sitting", 350);
        this.numberOfDays = days;
    }

    @Override
    public double calculatePrice(String petSize) {
        double daily = switch (petSize) {
            case "Small"  -> 350;
            case "Medium" -> 450;
            case "Large"  -> 550;
            default       -> 350;
        };
        return daily * numberOfDays;
    }

    public int getNumberOfDays() { return numberOfDays; }
}
