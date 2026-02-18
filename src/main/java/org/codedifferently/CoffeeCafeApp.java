package org.codedifferently;

import java.util.Scanner;

public class CoffeeCafeApp {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 🔹 Create 6 Customers
        Customer c1 = new Customer("Chris", "chris@gmail.com", 120);
        Customer c2 = new Customer("Derwin", "derwin@yahoo.com", 40);
        Customer c3 = new Customer("Henrietta", "henrietta@gmail.com", 260);
        Customer c4 = new Customer("Mason", "mason@gmail.com", 80);
        Customer c5 = new Customer("Jayden", "jayden@gmail.com", 310);
        Customer c6 = new Customer("Brian", "brian@yahoo.com", 10);

        //  Menu Items
        Purchase coffee = new Purchase("Coffee", 4.50, true);
        Purchase latte = new Purchase("Latte", 5.50, true);
        Purchase cappuccino = new Purchase("Cappuccino", 6.00, true);
        Purchase muffin = new Purchase("Muffin", 3.25, false);
        Purchase croissant = new Purchase("Croissant", 3.75, false);
        Purchase sandwich = new Purchase("Sandwich", 8.50, false);

        System.out.println("☕ Welcome to Triple C’s");
        System.out.println("Coffee. Code. Consistency.");
        System.out.println("--------------------------");

        // Select Customer
        System.out.println("Select Customer:");
        System.out.println("1) Chris");
        System.out.println("2) Derwin");
        System.out.println("3) Henrietta");
        System.out.println("4) Mason");
        System.out.println("5) Jayden");
        System.out.println("6) Brian");

        int choice;

        while (true) {
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                sc.next();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();
            break;
        }

        Customer current;

        if (choice == 1) current = c1;
        else if (choice == 2) current = c2;
        else if (choice == 3) current = c3;
        else if (choice == 4) current = c4;
        else if (choice == 5) current = c5;
        else current = c6;

        double purchasedTotal = 0;
        int purchasedPoints = 0;
        String allPurchasedItems = " ";

        while (true) {

            System.out.println("\n----- MENU -----");
            System.out.println("1) Coffee - $4.50");
            System.out.println("2) Latte - $5.50");
            System.out.println("3) Cappuccino - $6.00");
            System.out.println("4) Muffin - $3.25");
            System.out.println("5) Croissant - $3.75");
            System.out.println("6) Sandwich - $8.50");
            System.out.println("7) Finish Order");

            int itemChoice;

            while (true) {
                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number from the menu.");
                    sc.next();
                    continue;
                }

                itemChoice = sc.nextInt();
                break;
            }

            if (itemChoice == 7) break;

            Purchase selected = null;

            if (itemChoice == 1) selected = coffee;
            else if (itemChoice == 2) selected = latte;
            else if (itemChoice == 3) selected = cappuccino;
            else if (itemChoice == 4) selected = muffin;
            else if (itemChoice == 5) selected = croissant;
            else if (itemChoice == 6) selected = sandwich;
            else {
                System.out.println("Invalid choice.");
                continue;
            }

        // print out purchased items & price
            allPurchasedItems += selected.getItemName()
                    + "  $" + selected.getPrice()
                    + "\n";

            purchasedTotal += selected.getPrice();

                int earned = (int) selected.getPrice(); // $1 = 1 point
            purchasedPoints += (int) earned;

                System.out.println("Purchased Items: " + selected.getItemName() +
                        " | $" + selected.getPrice());

            }

            System.out.println("\n========= Welcome to Triple Cs!=========");
            System.out.println("Customer: " + current.getName());
            System.out.println("Purchased Items: " + "\n" + allPurchasedItems);
            System.out.println("Total: $" + purchasedTotal);
            System.out.println("Points toward reward: " + purchasedPoints);
            System.out.println("Total Points: " + current.getPoints());
            System.out.println("Tier Status: " + current.getTier());
            System.out.println("============================");

            // Redemption
            System.out.println("Redeem Free Drink (100 points)? (y/n)");
            sc.nextLine();
            String redeem = sc.nextLine();

            if (redeem.equalsIgnoreCase("y")) {
                current.redeemReward();
            }

            System.out.println("\nFinal Status:");
            System.out.println(current.getName() + " | "
                    + current.getTier() + " | "
                    + current.getPoints() + " points");

            sc.close();
        }
    }


