package org.codedifferently.cafedebleu;



public class Customer {
    private String name;
    private String email;

    private int drinksPurchased;
    private int lifetimeDrinks;

    // Tiers
    public enum Tier {
        BRONZE, SILVER, GOLD, PLATINUM
    }

    // Constructor
    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
        this.drinksPurchased = 0;
        this.lifetimeDrinks = 0;
    }

    // Getters
    public int getLifetimeDrinks() {
        return lifetimeDrinks;
    }

    public int getDrinksPurchased() {
        return drinksPurchased;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    // Determine tier based on lifetime drinks
    public Tier getTier() {
        if (lifetimeDrinks >= 50)
            return Tier.PLATINUM;
        if (lifetimeDrinks >= 25)
            return Tier.GOLD;
        if (lifetimeDrinks >= 10)
            return Tier.SILVER;
        return Tier.BRONZE;
    }

    // Threshold for reward based on tier
    public int getReward() {
        return switch (getTier()) {
            case BRONZE -> 5;
            case SILVER -> 4;
            case GOLD -> 3;
            case PLATINUM -> 2;
        };
    }

    // Add paid drinks
    public void incrementDrinksPurchased(int amount) {
        if (amount > 0) {
            drinksPurchased += amount;
            lifetimeDrinks += amount;
        }
    }

    // Add bonus progress (Golden Ticket)
    public void addBonusProgress(int amount) {
        if (amount > 0) {
            drinksPurchased += amount;
        }
    }

    // Check if eligible for reward
    public boolean isEligibleForReward() {
        return drinksPurchased >= getReward();
    }

    // Redeem reward
    public void redeemReward() {
        if (isEligibleForReward()) {
            drinksPurchased -= getReward();
        }
    }
}