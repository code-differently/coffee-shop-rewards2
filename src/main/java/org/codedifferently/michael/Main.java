package org.codedifferently.michael;

import java.util.Scanner;

public class Main {


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Name");
        String customerName = scanner.next();
        System.out.println("Enter Email");
        String customerEmail = scanner.next();

        // Menu items (Requirement: at least 3)
        CoffeeItem latte = new CoffeeItem("Latte", 4.50);
        CoffeeItem cappuccino = new CoffeeItem("Cappuccino", 5.00);
        CoffeeItem mocha = new CoffeeItem("Mocha", 6.50);

        CoffeeItem[] menu = {latte, cappuccino, mocha};

        // Example customer (matches assignment example)
        Customer customer = new Customer(customerName, customerEmail, 0);

        System.out.println("Welcome to Triple Cs!");

        boolean shopOpen = true;

        // Daily Sales Loop
        while (shopOpen) {

            System.out.println("\nCustomer: " + customer.getName()
                    + " | Drinks toward reward: "
                    + customer.getDrinksPurchased());



            for (int i = 0; i < menu.length; i++) {
                System.out.printf("%d. %s ($%.2f)%n",
                        i + 1,
                        menu[i].getName(),
                        menu[i].getPrice());
            }
            System.out.println("0. Close Shop");

            System.out.print("Select a drink: ");

            // Input validation (non-number)
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();

            // Close shop
            if (choice == 0) {
                shopOpen = false;
                break;
            }

            // Invalid menu selection
            if (choice < 1 || choice > menu.length) {
                System.out.println("Invalid selection. Try again.");
                continue;
            }

            CoffeeItem selected = menu[choice - 1];
            double price = selected.getPrice();

            // If reward ready → free drink
            if (customer.isRewardReady()) {
                price = 0;
                customer.resetRewards();
            } else {
                customer.addDrink();
            }

            System.out.printf("%s purchased a %s ($%.2f).%n",
                    customer.getName(),
                    selected.getName(),
                    price);

            // Golden Ticket Challenge
            if (price > 20) {
                customer.addDrink();
                System.out.println("Golden Ticket! Bonus reward point earned!");
            }

            // Check if reward reached
            if (customer.getDrinksPurchased() >= 5) {
                System.out.println("CONGRATS! Reward reached. Next drink is on us!");
            }
        }

        System.out.println("Shop closed. Have a great day!");
        scanner.close();
    }
}










