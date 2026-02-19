package org.codedifferently;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

//Menu items
        MenuItem latte = new MenuItem("latte", 4.00);
        MenuItem espresso = new MenuItem("espresso", 5.00);
        MenuItem hotChocolate = new MenuItem("hotChocolate", 3.00);
        MenuItem icedTea = new MenuItem("icedTea", 2.50);
        MenuItem bagel = new MenuItem("bagel", 2.00);
        MenuItem muffin = new MenuItem("muffin", 2.75);
        MenuItem quiche = new MenuItem("quiche", 4.00);
        MenuItem donut = new MenuItem("donut", 1.75);

        MenuItem[] menu = {latte, espresso, hotChocolate, icedTea, bagel, muffin, quiche, donut};


        System.out.println("Enter customer name: ");
        String name = sc.nextLine();

        System.out.println("Enter phone number: ");
        String phone = sc.nextLine();


        //welcome message
        System.out.println("Welcome to Corey's Crazy Cafe: " + name);

        Customer customer = new Customer(name, phone);

        MenuItem[] order = new MenuItem[20];
        int orderCount = 0;

        boolean ordering = true;
        double total = 0.0;

        while (ordering) {
            System.out.println("\nMenu:");
            for (int i = 0; i < menu.length; i++){
                System.out.printf("%d. %-15s $%.2f%n",
                        (i + 1),
                        menu[i].getName(),
                        menu[i].getPrice());
            }

            System.out.println("Choose item (0 to checkout): ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 0) {
                ordering = false;
            } else if (choice > 0 && choice <= menu.length) {

                MenuItem item = menu[choice -1];

                if(orderCount < order.length) {
                    order[orderCount++] = item;
                }

                if (customer.hasFreeDrink()){
                    System.out.println("Free drink applied!!!!");
                    customer.redeemFreeDrink();
                    order[orderCount - 1] = new MenuItem(item.getName() + " (FREE)", 0.00);

                }else {
                    total += item.getPrice();
                }

                customer.addDrink();

            }else {
                System.out.println("Invalid Choice.");
            }
        }
            if (total > 20) {
                System.out.println("Golden Ticket bonus earned!!!!!!");
                customer.addDrink();
            }

        System.out.println("\n========= RECEIPT =========");
        System.out.println("Customer: " + name);
        System.out.println("Phone: " + phone);
        System.out.println("---------------------------");

        for (int i = 0; i < orderCount; i++) {
            System.out.printf("%-15s $%.2f%n",
                    order[i].getName(),
                    order[i].getPrice());
        }

        System.out.println("---------------------------");
        System.out.printf("TOTAL:        $%.2f%n", total);
        System.out.println("===========================");
        System.out.println("Thank you for visiting!");


        sc.close();




    }
}




