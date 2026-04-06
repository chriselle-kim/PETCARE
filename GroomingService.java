public class GroomingService extends Service {

    private String groomingType;
    private boolean isPackage;

    // Price tables indexed by size: 0=Small, 1=Medium, 2=Large
    private static final double[] BATH_PRICES      = { 200, 350, 500 };
    private static final double[] FULLGROOM_PRICES = { 400, 650, 900 };
    private static final double[] NAIL_PRICES      = {  80, 100, 130 };
    private static final double[] DENTAL_PRICES    = { 150, 200, 280 };
    private static final double[] BASIC_PKG_PRICES = { 320, 500, 700 };
    private static final double[] PREMIUM_PKG_PRICES={ 600, 900,1200 };

    public static final String BATH_ONLY    = "Bath Only";
    public static final String FULL_GROOM   = "Full Groom";
    public static final String NAIL_TRIM    = "Nail Trim";
    public static final String DENTAL       = "Dental Cleaning";
    public static final String BASIC_PKG    = "Basic Package";
    public static final String PREMIUM_PKG  = "Premium Package";

    public GroomingService(String groomingType, boolean isPackage) {
        super(groomingType, "Grooming", getBase(groomingType));
        this.groomingType = groomingType;
        this.isPackage    = isPackage;
    }

    private static double getBase(String type) {
        return switch (type) {
            case BATH_ONLY   -> BATH_PRICES[0];
            case FULL_GROOM  -> FULLGROOM_PRICES[0];
            case NAIL_TRIM   -> NAIL_PRICES[0];
            case DENTAL      -> DENTAL_PRICES[0];
            case BASIC_PKG   -> BASIC_PKG_PRICES[0];
            case PREMIUM_PKG -> PREMIUM_PKG_PRICES[0];
            default          -> 200;
        };
    }

    @Override
    public double calculatePrice(String petSize) {
        double[] table = switch (groomingType) {
            case BATH_ONLY   -> BATH_PRICES;
            case FULL_GROOM  -> FULLGROOM_PRICES;
            case NAIL_TRIM   -> NAIL_PRICES;
            case DENTAL      -> DENTAL_PRICES;
            case BASIC_PKG   -> BASIC_PKG_PRICES;
            case PREMIUM_PKG -> PREMIUM_PKG_PRICES;
            default          -> BATH_PRICES;
        };
        int idx = switch (petSize) {
            case "Small"  -> 0;
            case "Medium" -> 1;
            case "Large"  -> 2;
            default       -> 0;
        };
        return table[idx];
    }

    public String  getGroomingType() { return groomingType; }
    public boolean isPackage()       { return isPackage; }
}
