public class BoardingService extends Service {

    private int     numberOfDays;
    private boolean includesMeals;
    private boolean includesGrooming;

    public BoardingService(int days, boolean meals, boolean grooming) {
        super("Boarding (" + days + " day" + (days > 1 ? "s" : "") + ")",
              "Boarding", 400);
        this.numberOfDays     = days;
        this.includesMeals    = meals;
        this.includesGrooming = grooming;
    }

    @Override
    public double calculatePrice(String petSize) {  //Price = daily rate (by size) x number of days + optional add-ons
        double daily = switch (petSize) {
            case "Small"  -> 400;
            case "Medium" -> 550;
            case "Large"  -> 700;
            default       -> 400;
        };
        double total = daily * numberOfDays;
        if (includesMeals)    total += 100.0 * numberOfDays;
        if (includesGrooming) total += 350.0;
        return total;
    }

    @Override
    public int getPointsEarned(String petSize) {
        return (int)(calculatePrice(petSize) / 8);
    }

    public int     getNumberOfDays(){
        return numberOfDays;
    }

    public boolean isIncludesMeals(){
        return includesMeals;
    }
    
    public boolean isIncludesGrooming(){
        return includesGrooming;
    }
}
