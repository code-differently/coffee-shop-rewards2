package mesheikbrown;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Welcome to Urban Brew");

        System.out.print("Enter customer name: ");
        String name = scan.nextLine();

        System.out.print("Enter customer email: ");
        String email = scan.nextLine();

        Customer customer = new Customer(name, email);

        CoffeeItem latte = new CoffeeItem("Latte", 4.50);
        CoffeeItem espresso = new CoffeeItem("Espresso", 3.00);
        CoffeeItem cappuccino = new CoffeeItem("Cappuccino", 5.00);
        CoffeeItem mocha = new CoffeeItem("Mocha", 4.75);
        CoffeeItem americano = new CoffeeItem("Americano", 3.50);

        CoffeeItem[] menu = {latte, espresso, cappuccino, mocha, americano};

        boolean shopOpen = true;

        while (shopOpen) {
            System.out.println("\n--- MENU ---");
            for (int i = 0; i < menu.length; i++) {
                System.out.println((i + 1) + ". " + menu[i].getName() + " ($" + menu[i].getPrice() + ")");
            }
            System.out.println("0. Close Shop");

            System.out.print("Choose a drink: ");
            int choice = scan.nextInt();

            if (choice == 0) {
                shopOpen = false;
                System.out.println("Shop closed for the day!");
                break;
            }

            if (choice < 1 || choice > menu.length) {
                System.out.println("Invalid choice. Try again.");
                continue;
            }

            CoffeeItem selectedDrink = menu[choice - 1];

            Purchase purchase = new Purchase(customer, selectedDrink);
            purchase.completePurchase();
        }

        scan.close();
    }
}
