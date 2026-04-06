public class Product {

    // Category constants used for filtering in the shop
    public static final String CAT_FOOD_DOG    = "Dog Food";
    public static final String CAT_FOOD_CAT    = "Cat Food";
    public static final String CAT_FOOD_OTHER  = "Other Pet Food";
    public static final String CAT_MEDICINE    = "Medicine";
    public static final String CAT_SUPPLEMENTS = "Supplements";
    public static final String CAT_GROOMING    = "Grooming Supplies";
    public static final String CAT_ACCESSORIES = "Accessories";
    public static final String CAT_TOYS        = "Toys";
    public static final String CAT_TREATS      = "Treats";
    public static final String CAT_PHARMACY    = "Pharmacy";

    private static int counter = 1;

    private String  productId;
    private String  name;
    private String  description;
    private String  category;
    private double  price;
    private int     stock;
    private String  brand;
    private boolean requiresPrescription;
    private boolean isRedeemable;
    private int     pointsCost; // If redeemable, how many points to redeem

    public Product(String name, String description, String category,
                   double price, int stock, String brand) {
        this.productId  = "PRD-" + String.format("%03d", counter++);
        this.name        = name;
        this.description = description;
        this.category    = category;
        this.price       = price;
        this.stock       = stock;
        this.brand       = brand;
        this.requiresPrescription = false;
        this.isRedeemable         = false;
        this.pointsCost           = 0;
    }

    public boolean isInStock()             { return stock > 0; }
    public void    sell(int qty)           { stock = Math.max(0, stock - qty); }
    public void    restock(int qty)        { stock += qty; }

    // Getters and setters
    public String  getProductId()                     { return productId; }
    public String  getName()                          { return name; }
    public void    setName(String n)                  { this.name = n; }
    public String  getDescription()                   { return description; }
    public String  getCategory()                      { return category; }
    public double  getPrice()                         { return price; }
    public void    setPrice(double p)                 { this.price = p; }
    public int     getStock()                         { return stock; }
    public void    setStock(int s)                    { this.stock = s; }
    public String  getBrand()                         { return brand; }
    public boolean requiresPrescription()             { return requiresPrescription; }
    public void    setRequiresPrescription(boolean r) { this.requiresPrescription = r; }
    public boolean isRedeemable()                     { return isRedeemable; }
    public void    setRedeemable(boolean r)           { this.isRedeemable = r; }
    public int     getPointsCost()                    { return pointsCost; }
    public void    setPointsCost(int p)               { this.pointsCost = p; }

    @Override
    public String toString() {
        return name + " - P" + String.format("%.2f", price)
            + (isInStock() ? "" : " [Out of Stock]");
    }
}
