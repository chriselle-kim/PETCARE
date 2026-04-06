import java.util.ArrayList;

public class Pet {

    public static final String SIZE_SMALL  = "Small";   // under 10 kg
    public static final String SIZE_MEDIUM = "Medium";  // 10-25 kg
    public static final String SIZE_LARGE  = "Large";   // over 25 kg

    public static final String SPECIES_DOG     = "Dog";
    public static final String SPECIES_CAT     = "Cat";
    public static final String SPECIES_BIRD    = "Bird";
    public static final String SPECIES_RABBIT  = "Rabbit";
    public static final String SPECIES_HAMSTER = "Hamster";
    public static final String SPECIES_OTHER   = "Other";

    // Fields
    private String  name;
    private String  species;
    private String  breed;
    private String  gender;
    private double  weight;
    private String  size;       // Auto-set from weight
    private String  birthday;   // YYYY-MM-DD
    private String  ownerUsername;
    private boolean isAngel;
    private String  notes;      // Allergies, special needs

    private ArrayList<VaccineRecord> vaccineRecords;
    private ArrayList<MedicalRecord> medicalHistory;

    public Pet(String name, String species, String breed,
               String gender, double weight, String birthday, String ownerUsername) {
        this.name          = name;
        this.species       = species;
        this.breed         = breed;
        this.gender        = gender;
        this.weight        = weight;
        this.birthday      = birthday;
        this.ownerUsername = ownerUsername;
        this.isAngel       = false;
        this.notes         = "";
        this.vaccineRecords = new ArrayList<>();
        this.medicalHistory = new ArrayList<>();
        updateSize();
    }

    // Automatically determines size from weight
    private void updateSize() {
        if      (weight < 10)  size = SIZE_SMALL;
        else if (weight <= 25) size = SIZE_MEDIUM;
        else                   size = SIZE_LARGE;
    }

    public void markAsAngel() { this.isAngel = true; }
    public boolean isAngel()  { return isAngel; }

    public void addVaccineRecord(VaccineRecord r) { vaccineRecords.add(r); }
    public void addMedicalRecord(MedicalRecord r) { medicalHistory.add(r); }

    public ArrayList<VaccineRecord> getVaccineRecords() { return vaccineRecords; }
    public ArrayList<MedicalRecord> getMedicalHistory()  { return medicalHistory; }

    // Getters and setters
    public String  getName()              { return name; }
    public void    setName(String n)      { this.name = n; }
    public String  getSpecies()           { return species; }
    public void    setSpecies(String s)   { this.species = s; }
    public String  getBreed()             { return breed; }
    public void    setBreed(String b)     { this.breed = b; }
    public String  getGender()            { return gender; }
    public void    setGender(String g)    { this.gender = g; }
    public double  getWeight()            { return weight; }
    public void    setWeight(double w)    { this.weight = w; updateSize(); }
    public String  getSize()              { return size; }
    public String  getBirthday()          { return birthday; }
    public void    setBirthday(String b)  { this.birthday = b; }
    public String  getOwnerUsername()     { return ownerUsername; }
    public String  getNotes()             { return notes; }
    public void    setNotes(String n)     { this.notes = n; }

    @Override
    public String toString() {
        return name + " (" + species + ", " + size + ")" + (isAngel ? " [Angel]" : "");
    }
}
