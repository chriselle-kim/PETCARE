
public class VaccineService extends Service {

    public static final String ANTI_RABIES   = "Anti-Rabies";
    public static final String DHPP          = "DHPP (5-in-1)";
    public static final String DHLPP         = "DHLPP (6-in-1)";
    public static final String BORDETELLA    = "Bordetella";
    public static final String LEPTOSPIROSIS = "Leptospirosis";
    public static final String FVRCP         = "FVRCP (Cat 3-in-1)";
    public static final String FELV          = "FeLV (Cat Leukemia)";

    private String batchNumber;

    public VaccineService(String vaccineType) {
        super(vaccineType, "Vaccination", priceFor(vaccineType));
    }

    private static double priceFor(String type) {
        return switch (type) {
            case ANTI_RABIES   -> 350;
            case DHPP          -> 500;
            case DHLPP         -> 600;
            case BORDETELLA    -> 400;
            case LEPTOSPIROSIS -> 350;
            case FVRCP         -> 500;
            case FELV          -> 600;
            default            -> 400;
        };
    }

    @Override
    public double calculatePrice(String petSize) {
        return basePrice; // Same price regardless of size
    }

    @Override
    public int getPointsEarned(String petSize) {
        return 50; // Fixed 50 points per vaccine
    }

    public String getBatchNumber()         { return batchNumber; }
    public void   setBatchNumber(String b) { this.batchNumber = b; }
}
