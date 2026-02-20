package org.codedifferently.cafedebleu;

public class CoffeeItem {

        private String name;
        private double price;

        public CoffeeItem(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public String getName() {
            return name; //
        }

        public void setName(String name) { // Setter for name (controlled update)
            if (name != null && !name.isBlank()) { // Validate: must not be null/blank
                this.name = name;
            }
        }

        public double getPrice() { // Getter for price
            return price; // Return the private field safely
        }

        public void setPrice(double price) { // Setter for price (controlled update)
            if (price >= 0) { // Validate: price cannot be negative
                this.price = price; // Update the field
            }
        }

        @Override // We are overriding Java’s default toString()
        public String toString() { // How this object prints as text
            return String.format("%s - $%.2f", name, price); // Example: Latte - $5.50
        }
    }

