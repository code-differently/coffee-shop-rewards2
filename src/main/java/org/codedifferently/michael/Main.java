package org.codedifferently.michael;

//this is the starting point of the program
import java.util.Scanner;

public class Main {

    //this is my main method where all classes compile and everything runs
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Create Multiple Customers
        // Each customer has a name
        Customer customer1 = new Customer("Michael", "555-1111");
        Customer customer2 = new Customer("William", "555-2222");
        Customer customer3 = new Customer("Wilfred", "555-3333");

        Customer currentCustomer1 = customer1; // Change if needed
        Customer currentCustomer2 = customer2;
        Customer currentCustomer3 = customer3;

        // Create 6 Menu Items (NO arrays)
        // each item is its own object variable
        Purchase coffee = new Purchase("Coffee", 3.50, true);
        Purchase latte = new Purchase("Latte", 4.50, true);
        Purchase tea = new Purchase("Tea", 2.75, true);
        Purchase sandwich = new Purchase("Sandwich", 6.25, false);
        Purchase muffin = new Purchase("Muffin", 3.25, false);
        Purchase cookie = new Purchase("Cookie", 2.00, false);

        double sessionTotal = 0;
        int sessionPoints = 0;
        boolean ordering = true;

        System.out.println("=================================");
        System.out.println("      Welcome to Triple C’s      ");
        System.out.println("=================================");

        // I have my while orderling loop
        // Keep showing the menu until the customer chooses to finish.
        //Inside the loop:
        //Show the menu
        //Ask for input
        //Match their choice
        //Add item price to session total
        //Add points
        //Print receipt line
        while (ordering) {

            System.out.println("\nMENU");
            System.out.println("1.");
            coffee.displayItem();
            System.out.println("2.");
            latte.displayItem();
            System.out.println("3.");
            tea.displayItem();
            System.out.println("4.");
            sandwich.displayItem();
            System.out.println("5.");
            muffin.displayItem();
            System.out.println("6.");
            cookie.displayItem();
            System.out.println("7. Redeem Free Drink (100 pts)");
            System.out.println("0. Finish Order");

            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();

            Purchase selectedItem = null;

            switch (choice) {
                case 1:
                    selectedItem = coffee;
                    break;
                case 2:
                    selectedItem = latte;
                    break;
                case 3:
                    selectedItem = tea;
                    break;
                case 4:
                    selectedItem = sandwich;
                    break;
                case 5:
                    selectedItem = muffin;
                    break;
                case 6:
                    selectedItem = cookie;
                    break;

                case 7:
                    if (currentCustomer1.redeemFreeDrink()) {
                        System.out.println("Free drink redeemed! 100 points used.");
                    } else {
                        System.out.println("Not enough points for redemption.");
                    }
                    break;

                case 0:
                    ordering = false;
                    break;

                default:
                    System.out.println("Invalid selection.");
            }

            if (selectedItem != null) {

                System.out.printf("Added: %-15s $%.2f\n", selectedItem.getItemName(), selectedItem.getPrice());

                // If they choose option 7: If they have enough:
                //100 points removed
                //Free drink message
                //If not:
                //Denied
                sessionTotal += selectedItem.getPrice();

                // created two variables Every time they order: This keeps track of:
                //How much they spent
                //How many points they earned during THIS visit
                int earned;
                if (selectedItem.isDrink()) {
                    earned = 10;
                } else {
                    earned = 5;
                }

                currentCustomer1.addPoints(earned);
                sessionPoints += earned;
            }
        }

        // Final Checkout Summary
        // after that we print
        System.out.println("\n========== RECEIPT ==========");
        System.out.printf("Session Total: $%.2f\n", sessionTotal);
        System.out.println("Points Earned This Session: " + sessionPoints);
        System.out.println("=============================\n");

        // Final Customer Status
        // then we print
        // The tier is automatically calculated based on total points.
        System.out.println("Customer Summary");
        System.out.println("---------------------------------");
        System.out.println("Name  | Tier   | Points");
        System.out.println(currentCustomer1.getName() + " | " + currentCustomer1.getTier() + " | " + currentCustomer1.getPoints());

        scanner.close();
    }
}
// I built a small coffe shop system called triple c's, & it has 3 main parts
// 1. Customer → stores customer info and points
// 2. Purchase → represents menu items
//3. Main → runs the register (the actual program)
// How Everything Connects
//Here’s the big picture:
//Customer stores:
//Name
//Points
//Tier
//Purchase stores:
//Item name
//Price
//Is it a drink?
//Main:
//Lets customer choose items
//Updates totals
//Calls methods from Customer
//Calls methods from Purchase
//Everything talks to each other




