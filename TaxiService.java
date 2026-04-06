public class TaxiService extends Service {

    private String pickupAddress;
    private String dropoffAddress;
    private double distanceKm;

    public TaxiService(String pickup, String dropoff, double distanceKm) {
        super("Pet Taxi", "Pet Taxi", 150);
        this.pickupAddress  = pickup;
        this.dropoffAddress = dropoff;
        this.distanceKm     = distanceKm;
    }

    @Override
    public double calculatePrice(String petSize) {
        double perKm = switch (petSize) {
            case "Small"  -> 18;
            case "Medium" -> 22;
            case "Large"  -> 30;
            default       -> 20;
        };
        return 150 + (perKm * distanceKm);
    }

    @Override
    public int getPointsEarned(String petSize) { return 20; }

    public String getPickupAddress()  { return pickupAddress; }
    public String getDropoffAddress() { return dropoffAddress; }
    public double getDistanceKm()     { return distanceKm; }
}
