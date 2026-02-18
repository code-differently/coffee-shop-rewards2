package mesheikbrown;

public class Purchase {

    private double amount;

    public Purchase(double amount){
        this.amount = amount;
    }

    public int calculatePoints(){
        return (int) (amount / 5);
    }

    public void  givePoints(Customer customer){
        int pointsEarned = calculatePoints();
        customer.addPoints(pointsEarned);
        System.out.println(customer.getName() + " earned " + pointsEarned + " points! ");
    }

    public double getAmount() {
        return amount;
    }


}
