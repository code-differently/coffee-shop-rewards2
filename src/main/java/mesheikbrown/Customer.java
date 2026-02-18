package mesheikbrown;

public class Customer {

    private String name;
    private String phoneNumber;
    private int points;

    //Default constructor
    Customer() {
        name = "";
        phoneNumber = "";
        points = 0;
    }

    // Parameterized Constructor
    Customer(String name, String phoneNumber, int points) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.points = points;
    }

    //Getter
    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public int getPoints() {
        return points;
    }

    //Setter

    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    // Add points to the customer's total
    public void addPoints(int amount) {
        if (amount > 0) {
            points = amount;
        } else {
            System.out.println("Cannot add negative point !");
        }

    }

    //Check of the customer has enough points for a reward
    public boolean hasRewards(){
        return points >= 5;
    }

    // Use a reward and subtract points
    public void useReward() {
        if (points >= 5) {
            points -= 5;
            System.out.println("Reward used! 5 points deducted.");
        }


}}