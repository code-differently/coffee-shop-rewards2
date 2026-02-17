package mesheikbrown;

public class Customer {

    private String name;
    private String phoneNumber;
    private int points;

    //Default constructor
    Customer(){
    name = "";
    phoneNumber = "";
    points = 0;
    }

    // Parameterized Constructor
    Customer( String name, String phoneNumber, int points){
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

    //How Customers Earn Points
    public void addPoints(int amount){
        points = amount;
    }
}
