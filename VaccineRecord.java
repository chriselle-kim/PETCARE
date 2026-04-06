public class VaccineRecord {

    private String petName;
    private String vaccineName;
    private String dateGiven;    // YYYY-MM-DD
    private String nextDueDate;  // YYYY-MM-DD
    private String givenBy;      // Vet name
    private String batchNumber;
    private String notes;

    public VaccineRecord(String petName, String vaccineName, String dateGiven,
                         String nextDueDate, String givenBy,
                         String batchNumber, String notes) {
        this.petName      = petName;
        this.vaccineName  = vaccineName;
        this.dateGiven    = dateGiven;
        this.nextDueDate  = nextDueDate;
        this.givenBy      = givenBy;
        this.batchNumber  = batchNumber;
        this.notes        = notes != null ? notes : "";
    }

    public String getPetName()     { return petName; }
    public String getVaccineName() { return vaccineName; }
    public String getDateGiven()   { return dateGiven; }
    public String getNextDueDate() { return nextDueDate; }
    public String getGivenBy()     { return givenBy; }
    public String getBatchNumber() { return batchNumber; }
    public String getNotes()       { return notes; }
}
