package org.codedifferently;

public class Customer {
   final  private String name;
   final private String email;
    private int drink;

    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
        this.drink = 0;

    }

    public String getName() {
        return name.substring(0,1).toUpperCase() + name.substring(1).toLowerCase();
    }



    public String getEmail() {
        return email;
    }


    public int getDrink() {
        return drink;
    }

    public void addDrink(){
        this.drink++;
    }
    public boolean isEligibleForFreeDrink(){
        return drink >= 5;
    }
    public void redeemFreeDrink(){
        if(isEligibleForFreeDrink()){
            drink -= 5;
            System.out.println("Congratulations! You have redeemed a free drink.");
        } else {
            System.out.println("Sorry, you are not eligible for a free drink yet. Keep purchasing to earn more points!");
        }
    }
}
