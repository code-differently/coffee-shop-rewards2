package org.codedifferently.michael;

public class Customer {
    private String name;
    private String email;
    private int drinksPurchased;

    public Customer(String name, String email, int drinksPurchased) {
        this.name = name;
        this.email = email;
        this.drinksPurchased = drinksPurchased;
    }

    public String getName() {
        return name;
    }

    public int getDrinksPurchased() {
        return drinksPurchased;
    }

    // Add a drink toward reward
    public void addDrink() {
        drinksPurchased++;
    }

    // Check if next drink is free
    public boolean isRewardReady() {
        return drinksPurchased >= 5;
    }

    // Reset after free drink
    public void resetRewards() {
        drinksPurchased = 0;
    }
}










