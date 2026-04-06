//AdoptionService is wala ko lang danay gin inclusesz, sir

public class AdoptionService extends Service {

    private boolean isDonation;
    private double  donationAmount;

    public AdoptionService(boolean isDonation, double donationAmount) {
        super(isDonation ? "Donation" : "Pet Adoption",
              "Adoption",
              isDonation ? donationAmount : 500);
        this.isDonation     = isDonation;
        this.donationAmount = donationAmount;
    }

    @Override
    public double calculatePrice(String petSize) {
        return isDonation ? donationAmount : 500;
    }

    @Override
    public int getPointsEarned(String petSize) {
        return isDonation ? (int)(donationAmount / 5) : 100;
    }

    public boolean isDonation(){
        return isDonation;
    }

    public double  getDonationAmount(){
        return donationAmount;
    }
}
