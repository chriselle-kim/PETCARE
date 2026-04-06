public class TrainingService extends Service {

    public static final String BASIC_OBEDIENCE       = "Basic Obedience";
    public static final String ADVANCED_OBEDIENCE    = "Advanced Obedience";
    public static final String POTTY_TRAINING        = "Potty Training";
    public static final String BEHAVIORAL_CORRECTION = "Behavioral Correction";
    public static final String TRICK_TRAINING        = "Trick Training";
    public static final String AGILITY               = "Agility Training";

    private int sessions;

    public TrainingService(String trainingType, int sessions) {
        super(trainingType + " (" + sessions + " session" + (sessions > 1 ? "s" : "") + ")",
              "Training", sessionPrice(trainingType));
        this.sessions = sessions;
    }

    private static double sessionPrice(String type) {
        return switch (type) {
            case BASIC_OBEDIENCE       -> 800;
            case ADVANCED_OBEDIENCE    -> 1200;
            case POTTY_TRAINING        -> 700;
            case BEHAVIORAL_CORRECTION -> 1000;
            case TRICK_TRAINING        -> 900;
            case AGILITY               -> 1500;
            default                    -> 800;
        };
    }

    @Override
    public double calculatePrice(String petSize) {
        return basePrice * sessions;
    }

    @Override
    public int getPointsEarned(String petSize) {
        return (int)(calculatePrice(petSize) / 8);
    }

    public int getSessions() { return sessions; }
}
