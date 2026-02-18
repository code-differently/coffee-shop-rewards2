package org.codedifferently;


    public class Purchase {

        private String itemName;
        private double price;
        private boolean isDrink;

        public Purchase(String itemName, double price, boolean isDrink) {
            this.itemName = itemName;
            this.price = price;
            this.isDrink = isDrink;
        }



        public String getItemName() { return itemName; }
        public double getPrice() { return price; }
        public boolean isDrink() { return isDrink; }
    }


