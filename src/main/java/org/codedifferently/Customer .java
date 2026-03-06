package org.codedifferently;

class Customer {

    private String name;
    private String email;
    private int drinksPurchased;

    // Constructor
    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
        this.drinksPurchased = 0;
    }

    // Increment drink count
    public void addDrink() {
        drinksPurchased++;
    }

    // Check if reward earned
    public boolean hasReward() {
        return drinksPurchased >= 5;
    }

    public int getDrinksPurchased() {
        return drinksPurchased;
    }

    public String getName() {
        return name;
    }
}








