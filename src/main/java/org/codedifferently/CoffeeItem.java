package org.codedifferently;

public class CoffeeItem {
        private String name;
        private double price;
        private int rewardPoints;

        public CoffeeItem(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            if(price>=0){
                this.price = price;
            } else {
                System.out.println("Price cannot be negative.");
            }
        }

}
