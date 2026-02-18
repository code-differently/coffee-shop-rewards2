package org.codedifferently.masonbrown;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        customer customer = new customer(
                "Mason",
                27.99,
                "bagel",
                5000,
                true,
                "Gold",
                "3024551922", true);

        Scanner scanner = new Scanner(System.in);
        boolean mainmenurunning = true;

        purchase BaconEggandCheese = new purchase(5.95, "Bacon egg and cheese", false, 60, 600);
        purchase Bagelwithcreamcheese = new purchase(3.99, "Bagel with cream cheese", false, 40, 400);
        purchase chickenandwaffles = new purchase(11.95, "Homestyle chicken and waffles", false, 120, 1200);
        purchase steakandeggs = new purchase(18.95, "Steak and eggs", false, 190, 1900);
        purchase honeywatertea = new purchase(2.99, "Honey water tea", true, 30, 300);
        purchase coffee = new purchase(2.09, "Coffee", true, 20, 200);

        while (mainmenurunning) {
            double totaltracker=0.0;

            System.out.println("\nWelcome to Triple C's!");
            System.out.println("Are you a rewards member?");
            System.out.println("1. Yes");
            System.out.println("2. No");
            System.out.println("0. Exit");

            String stringuserinputmenu = scanner.nextLine();

            switch (stringuserinputmenu) {

                case "1":

                    System.out.println("Enter your phone number:");
                    String stringuserinputpn = scanner.nextLine();

                    if (stringuserinputpn.equals(customer.getPhonenumber())) {

                        boolean secondmenurunning = true;

                        while (secondmenurunning) {

                            System.out.println("\nWelcome " + customer.getName());
                            System.out.println("You have " + customer.getPointsearned() + " redeemable points.");
                            System.out.println("Current Tier: " + customer.getCurrenttier());
                            System.out.println("What would you like to order?");
                            System.out.println("1. Bacon egg and cheese");
                            System.out.println("2. Bagel with cream cheese");
                            System.out.println("3. Homemade Chicken and Waffles");
                            System.out.println("4. Steak and Eggs");
                            System.out.println("5. Honey water tea");
                            System.out.println("6. Coffee");
                            System.out.println("7. Quit this order");

                            String orderinput = scanner.nextLine();

                            switch (orderinput) {
                                case "1":
                                    BaconEggandCheese.processPurchase(customer, scanner);
                                    customer.updatetier();
                                    totaltracker+=5.95;
                                    System.out.println("You spent a total of " + totaltracker);
                                    break;
                                case "2":
                                    Bagelwithcreamcheese.processPurchase(customer, scanner);
                                    customer.updatetier();
                                    totaltracker+=3.99;
                                    System.out.println("You spent a total of " + totaltracker);
                                    break;
                                case "3":
                                    chickenandwaffles.processPurchase(customer, scanner);
                                    customer.updatetier();
                                    totaltracker+=11.95;
                                    System.out.println("You spent a total of " + totaltracker);
                                    break;
                                case "4":
                                    steakandeggs.processPurchase(customer, scanner);
                                    customer.updatetier();
                                    totaltracker+=18.95;
                                    System.out.println("You spent a total of " + totaltracker);
                                    break;
                                case "5":
                                    honeywatertea.processPurchase(customer, scanner);
                                    customer.updatetier();
                                    totaltracker+=2.99;
                                    System.out.println("You spent a total of " + totaltracker);
                                    break;

                                case "6":
                                    coffee.processPurchase(customer, scanner);
                                    customer.updatetier();
                                    totaltracker+=2.99;
                                    System.out.println("You spent a total of " + totaltracker);
                                    break;
                                case "7":
                                    secondmenurunning = false;
                                    break;
                                default:
                                    System.out.println("Invalid selection.");
                            }
                        }

                    } else {
                        System.out.println("Invalid member phone number.");
                    }

                    break;

                case "2":
                    mainmenurunning=false;
                  customer = customer.signupmenu();
                    mainmenurunning = true;
                    break;

                case "0":
                    mainmenurunning = false;
                    break;

                default:
                    System.out.println("Invalid selection.");
            }
        }

        scanner.close();

    }
}
