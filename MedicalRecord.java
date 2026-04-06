public class MedicalRecord {

    public static final String TYPE_CHECKUP   = "Checkup";
    public static final String TYPE_DIAGNOSIS = "Diagnosis";
    public static final String TYPE_TREATMENT = "Treatment";
    public static final String TYPE_SURGERY   = "Surgery";
    public static final String TYPE_EMERGENCY = "Emergency";
    public static final String TYPE_LAB       = "Lab Result";
    public static final String TYPE_OTHER     = "Other";

    private String petName;
    private String type;
    private String date;          // YYYY-MM-DD
    private String vetName;
    private String diagnosis;
    private String treatment;
    private String prescription;
    private String followUpNotes;
    private double consultationFee;

    public MedicalRecord(String petName, String type, String date, String vetName,
                         String diagnosis, String treatment, String prescription,
                         String followUpNotes, double consultationFee) {
        this.petName         = petName;
        this.type            = type;
        this.date            = date;
        this.vetName         = vetName;
        this.diagnosis       = diagnosis;
        this.treatment       = treatment;
        this.prescription    = prescription;
        this.followUpNotes   = followUpNotes;
        this.consultationFee = consultationFee;
    }

    public String getPetName()         { return petName; }
    public String getType()            { return type; }
    public String getDate()            { return date; }
    public String getVetName()         { return vetName; }
    public String getDiagnosis()       { return diagnosis; }
    public String getTreatment()       { return treatment; }
    public String getPrescription()    { return prescription; }
    public String getFollowUpNotes()   { return followUpNotes; }
    public double getConsultationFee() { return consultationFee; }
}
