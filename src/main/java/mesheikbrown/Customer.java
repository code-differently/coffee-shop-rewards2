package mesheikbrown;

public class Customer {

    private String name;
    private String email;
    private int drinksPurchased;


    //Default constructor
    Customer() {
        name = "";
        email = "";
        drinksPurchased = 0;
    }

    // Parameterized Constructor
    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
        this.drinksPurchased = 0;
    }

    //Getter
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getDrinksPurchased() {
        return drinksPurchased;
    }

    //Setter

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void purchaseDrink() {
        drinksPurchased++;
    }

    // Add points to the customer's total
    public boolean hasReward() {
        return drinksPurchased >= 5;
    }

    public void useReward() {
        drinksPurchased = 0;
    }}