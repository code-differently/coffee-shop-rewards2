package org.codedifferently;

public class Customer {


        private String name;
        private String email;
        private int points;

        // Default Constructor
        public Customer() {
            this.name = "Guest";
            this.email = "N/A";
            this.points = 0;
        }

        // Parameterized Constructor
        public Customer(String name, String email, int points) {
            this.name = name;
            this.email = email;
            this.points = points;
        }

        // Getters & Setters
        public String getName() { return name; }
        public String getPhoneNumber() { return email; }
        public int getPoints() { return points; }

        public void setName(String name) { this.name = name; }
        public void setPhoneNumber(String phoneNumber) { this.email = phoneNumber; }
        public void setPoints(int points) { this.points = points; }



        // Add points
        public void addPoints(int earned) {
            this.points += earned;
        }


        // Redeem reward
        //Create a method to check if the customer is eligible for a Reward
        // (e.g., if they have bought 5 drinks, the next one is free).
        public void redeemReward() {
            if (points >= 100) {
                points -= 100;
                System.out.println(" Free Drink Redeemed!");
            } else {
                System.out.println(" Not enough points for reward.");
            }
        }

        // Tier System
        public String getTier() {
            if (points >= 300) return "Gold";
            else if (points >= 150) return "Silver";
            else return "Bronze";
        }
    }
