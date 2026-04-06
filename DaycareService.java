public class DaycareService extends Service {

    private int numberOfDays;

    public DaycareService(int days) {
        super("Daycare (" + days + " day" + (days > 1 ? "s" : "") + ")",
              "Daycare", 250);
        this.numberOfDays = days;
    }

    @Override
    public double calculatePrice(String petSize) {
        double daily = switch (petSize) {
            case "Small"  -> 250;
            case "Medium" -> 350;
            case "Large"  -> 450;
            default       -> 250;
        };
        return daily * numberOfDays;
    }

    public int getNumberOfDays() { return numberOfDays; }
}
