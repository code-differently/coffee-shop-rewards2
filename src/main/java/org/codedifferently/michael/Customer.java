package org.codedifferently.michael;

// class blueprint for creating customers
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

        public void addDrink() {
            drinksPurchased++;
        }

        public boolean reachedReward() {
            return drinksPurchased == 5;
        }

        public boolean hasFreeDrink() {
            return drinksPurchased > 5;
        }

        public void redeemFreeDrink() {
            drinksPurchased = 0;
        }
    }







