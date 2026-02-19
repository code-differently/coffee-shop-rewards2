package org.codedifferently.michael;

// class blueprint for creating customers
public class Customer {

        // here I have my Fields and variables inside the class
        // Each customer has a name, phone number, & points
        // each customer has thier own copy of these
        private String name;
        private String phoneNumber;
        private int points;

        // here I have my  Constructors for the customer class that I have created
        // because if we don't give any information, the customer:
        //Has empty name
        //Empty phone number
        //Starts with 0 points
        // Nobody starts Gold at Triple C’s.
        public Customer() {
            this.name = "";
            this.phoneNumber = "";
            this.points = 0; // Nobody starts Gold at Triple C's
        }

        // Parameterized Constructor
        // this lets me creat customers like Customer customer1 = new Customer("Michael", "555-1111"); in our main method
        // Even here — points still start at 0.
        public Customer(String name, String phoneNumber) {
            this.name = name;
            this.phoneNumber = phoneNumber;
            this.points = 0; // Everyone starts at 0
        }

        // Getters to collect and return customer information as input data
        public String getName() {
            return name;
        }

        public String getPhoneNumber() {
            return phoneNumber;
        }

        public int getPoints() {
            return points;
        }

        // Setters to collect and return customer information as input data
        public void setName(String name) {
            this.name = name;
        }

        public void setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
        }

        public void setPoints(int points) {
            if (points < 0) {
                this.points = 0;
            } else {
                this.points = points;
            }
        }

        // below are all my methods for what a customer can do
        // Add Points
        // When they buy something:
        //If it's a drink → 10 points
        //If it's food → 5 point's
        // Points increase
        public void addPoints(int earnedPoints) {
            if (earnedPoints > 0) {
                points += earnedPoints;
            }
        }

        // Redeem Free Drink (100 points)
        // If customer has 100 or more points:
        //Subtract 100
        //Return true
        //If not:
        //Do nothing
        //Return false
        public boolean redeemFreeDrink() {
            if (points >= 100) {
                points -= 100;
                return true;
            }
            return false;
        }

        // Determine Tier
        // This checks how many points they have:
        //0–99 → Bronze
        //100–199 → Silver
        //200+ → Gold
        //So tier updates automatically based on points.
        public String getTier() {
            if (points >= 200) {
                return "Gold";
            } else if (points >= 100) {
                return "Silver";
            } else {
                return "Bronze";
            }
        }
    }



