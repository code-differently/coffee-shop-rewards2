package org.codedifferently.michael;

// this represents my menu item
public class Purchase {

        // each item  has the following below
        // The boolean isDrink helps us decide how many points to give.
        private String itemName;
        private double price;
        private boolean isDrink;

        public Purchase(String itemName, double price, boolean isDrink) {
            this.itemName = itemName;
            this.price = price;
            this.isDrink = isDrink;
        }
        // getter to return item name
        public String getItemName() {
            return itemName;
        }
        // getter to return item price
        public double getPrice() {
            return price;
        }
        // boolean method to decide how many points user gets when they purchase a drink
        public boolean isDrink() {
            return isDrink;
        }
        // method used to print exact percantage of points customer receives by the instance variables item name & price
        public void displayItem() {
            System.out.printf("%-15s $%.2f\n", itemName, price);
        }
    }


