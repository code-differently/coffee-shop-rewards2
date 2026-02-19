package org.codedifferently;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        double grandTotal = 0.0;
        double transactionTotal = 0.0;
        int totalDrinksPurchased = 0;
        int freeDrinkCount = 0;
        Scanner scan = new Scanner(System.in);
        CoffeeItem coco = new CoffeeItem("Cocoa", 4.50);
        CoffeeItem latte = new CoffeeItem("Latte", 5.00);
        CoffeeItem espresso = new CoffeeItem("Espresso", 3.00);
        System.out.println("Welcome to the Code and Coffee Shop!");
        System.out.println("Please enter your name:");
        String name = scan.nextLine();
        System.out.println("Please enter your email:");
        String email = scan.nextLine();
        Customer customer = new Customer(name, email);

        boolean isShopOpen = true;
        while (isShopOpen) {

            System.out.println("\nCoffee and Food Menu:");
            System.out.println("=====================");
            System.out.println("1. " + coco.getName() + " - $" + String.format("%.2f", coco.getPrice()));
            System.out.println("2. " + latte.getName() + " - $" + String.format("%.2f", latte.getPrice()));
            System.out.println("3. " + espresso.getName() + " - $" + String.format("%.2f", espresso.getPrice()));

            System.out.println("Select 1-3 to order a drink");

            if (!scan.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number between 1 and 3.");
                scan.nextLine(); // Clear the invalid input
                continue;
            }
            int choice = scan.nextInt();
            scan.nextLine();


            CoffeeItem selectDrink;

            if (choice == 1) {
                selectDrink = coco;
            } else if (choice == 2) {
                selectDrink = latte;
            } else if (choice == 3) {
                selectDrink = espresso;
            } else {
                System.out.println("Invalid choice. Please select a number between 1 and 3.");
                continue;
            }
            double total = 0.0;

            System.out.println("\nCustomer Rewards Program: " + customer.getName() + " - Drinks Purchased: " + customer.getDrink());
            System.out.println("================================");
            customer.addDrink();

            if (customer.isEligibleForFreeDrink()) {
                System.out.println("Congratulations! You have earned a free drink!");
                System.out.println("================================");
                customer.redeemFreeDrink();
                freeDrinkCount++;
                totalDrinksPurchased++;
            } else {
                System.out.println("================================");
                System.out.println("Sorry, you are not eligible for a free drink yet till you reach 5 points. Keep purchasing to earn more points!");
                System.out.println("You have purchased " + customer.getDrink() + " drink(s).");
                System.out.println("================================");
                total= selectDrink.getPrice();
                System.out.println("Cost: $" + String.format("%.2f", total));

                grandTotal += total;
                transactionTotal += total;
                System.out.println("Your current total is: $" + String.format("%.2f", grandTotal));
                totalDrinksPurchased++;
                System.out.println("Would you like to order another drink? (yes/no)");
                String answer = scan.nextLine();
                if (answer.equalsIgnoreCase("no")) {
                    if (transactionTotal > 20.0) {
                        System.out.println("Golden Ticket Alert! You have spent over $20.00");
                        System.out.println("You won 1 bonus point!");
                        customer.addDrink();

                    }
                    isShopOpen = false;
                }
            }
        }
        System.out.println("\nFinal Receipt:");
        System.out.println("================================");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Email: " + customer.getEmail());
        System.out.println("Total Drinks Purchased: " + totalDrinksPurchased);
        System.out.println("Free Drinks Redeemed: " + freeDrinkCount);
        System.out.println("Grand Total: $" + String.format("%.2f", grandTotal));
        System.out.println("================================");
        System.out.println("Thank you for visiting the Code and Coffee Shop! Goodbye!");

        scan.close();
    }

}