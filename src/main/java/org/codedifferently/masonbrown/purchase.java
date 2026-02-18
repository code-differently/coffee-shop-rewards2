package org.codedifferently.masonbrown;

import java.util.Scanner;

public class purchase {

    private double price;
    private String itemname;
    private boolean isdrink;
    private int itempoints;
    private int itempointstobuy;


    public purchase(double price, String itemname, boolean isdrink, int itempoints, int itempointstobuy) {
        this.price = price;
        this.itemname = itemname;
        this.isdrink = isdrink;
        this.itempoints = itempoints;
        this.itempointstobuy = itempointstobuy;
    }

    //
    public void processPurchase(customer customer, Scanner scanner) {
        if (customer.getPointsearned() >= 100) {
            System.out.println("You have enough points for a drink. Cool down with our new Honey tes water!");

            int userchoice;
            System.out.println("1. Use 100 points" + "\n" + "2. Maybe another time");
            userchoice = scanner.nextInt();
            switch (userchoice){
                case 1:
                    int newBalance = customer.getPointsearned() - 160;
                    customer.setPointsearned(newBalance);

                    System.out.println("Thank you " + customer.getName() + ", your new rewards balance is " + newBalance);
                    break;
                case 2:
                    break;
            }
        }
        if (customer.getPointsearned() >= itempointstobuy) {

            System.out.println("Would you like to redeem your rewards points for this item?");
            System.out.println("1. Yes");
            System.out.println("2. No, I'll pay.");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                int newBalance = customer.getPointsearned() - itempointstobuy;
                customer.setPointsearned(newBalance);
                System.out.println("Thank you, your new rewards balance is " + newBalance);
            } else {
                System.out.println("Ok, that'll be $" + price);
                customer.setPointsearned(customer.getPointsearned() + itempoints);

            }

        } else {
            System.out.println("Your total is $" + price);
            customer.setPointsearned(customer.getPointsearned() + itempoints);
        }
    }

    public double getPrice() {
        return price;
    }

    public String getItemname() {
        return itemname;
    }
}