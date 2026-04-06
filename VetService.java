
public class VetService extends Service {

    // General consultations
    public static final String WELLNESS_CHECKUP  = "Wellness Check-up";
    public static final String SICK_VISIT        = "Sick Visit";
    public static final String EMERGENCY         = "Emergency Visit";

    // Diagnostics and lab
    public static final String LAB_WORK          = "Laboratory Work";
    public static final String XRAY              = "X-Ray";
    public static final String ULTRASOUND        = "Ultrasound";
    public static final String BLOOD_TEST        = "Blood Test";

    // Medical procedures
    public static final String DEWORMING         = "Deworming";
    public static final String MICROCHIPPING     = "Microchipping";
    public static final String SPAY_NEUTER       = "Spay/Neuter";
    public static final String DENTAL_CLEANING   = "Dental Cleaning";
    public static final String WOUND_TREATMENT   = "Wound Treatment";
    public static final String EAR_TREATMENT     = "Ear Treatment";
    public static final String FLEA_TREATMENT    = "Flea Treatment";
    public static final String EYE_TREATMENT     = "Eye Treatment";
    public static final String ALLERGY_TREATMENT = "Allergy Treatment";
    public static final String SURGERY           = "Surgery";

    private String assignedVet;

    public VetService(String vetType) {
        super(vetType, "Veterinary", baseFor(vetType));
    }

    private static double baseFor(String type) {
        return switch (type) {
            case WELLNESS_CHECKUP  -> 350;
            case SICK_VISIT        -> 500;
            case EMERGENCY         -> 1000;
            case LAB_WORK          -> 600;
            case XRAY              -> 800;
            case ULTRASOUND        -> 1200;
            case BLOOD_TEST        -> 550;
            case DEWORMING         -> 200;
            case MICROCHIPPING     -> 500;
            case SPAY_NEUTER       -> 1500;
            case DENTAL_CLEANING   -> 900;
            case WOUND_TREATMENT   -> 400;
            case EAR_TREATMENT     -> 300;
            case FLEA_TREATMENT    -> 350;
            case EYE_TREATMENT     -> 300;
            case ALLERGY_TREATMENT -> 450;
            case SURGERY           -> 3000;
            default                -> 400;
        };
    }

    @Override
    public double calculatePrice(String petSize) {
        return basePrice; // Flat fee - size does not affect vet fees
    }

    public String getAssignedVet()         { return assignedVet; }
    public void   setAssignedVet(String v) { this.assignedVet = v; }
}
