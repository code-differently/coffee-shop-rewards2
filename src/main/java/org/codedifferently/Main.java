package org.codedifferently;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Menu Items
        CoffeeItem latte = new CoffeeItem("Latte", 4.50);
        CoffeeItem cappuccino = new CoffeeItem("Cappuccino", 4.00);
        CoffeeItem espresso = new CoffeeItem("Espresso", 3.00);

        System.out.println("Welcome to Triple C's!");

        // Create customer
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your email: ");
        String email = scanner.nextLine();

        Customer customer = new Customer(name, email);

        boolean shopOpen = true;

        while (shopOpen) {

            System.out.println("\nMenu");
            System.out.println("1. Latte - $" + latte.getPrice());
            System.out.println("2. Cappuccino - $" + cappuccino.getPrice());
            System.out.println("3. Espresso - $" + espresso.getPrice());
            System.out.println("4. Exit");

            System.out.print("Choose a drink: ");
            int choice = scanner.nextInt();

            CoffeeItem selected = null;

            if (choice == 1) {
                selected = latte;
            } else if (choice == 2) {
                selected = cappuccino;
            } else if (choice == 3) {
                selected = espresso;
            } else if (choice == 4) {
                shopOpen = false;
                continue;
            } else {
                System.out.println("Invalid choice.");
                continue;
            }

            customer.addDrink();

            if (customer.hasReward()) {
                System.out.println("CONGRATS! Reward reached. Your drink is FREE!");
            } else {
                System.out.println(customer.getName() + " purchased a " +
                        selected.getName() + " ($" + selected.getPrice() + ")");
            }

            System.out.println("Drinks toward reward: " + customer.getDrinksPurchased());
        }

        System.out.println("Shop closed.");
        scanner.close();
    }
}