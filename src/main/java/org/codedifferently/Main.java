package org.codedifferently;

import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int drinkCount =0;
        boolean storeOpen = true;
        CoffeeItem drink1 = new CoffeeItem("Sugar Cookie Latte", 8);
        CoffeeItem drink2 = new CoffeeItem("Acai Berry Blast", 7);
        CoffeeItem drink3 = new CoffeeItem("Henny y Horchata", 13);
        double tab = 0;
        Customer cust1 = null;

        while (storeOpen) {
            cust1 = Customer.greetCustomer();
            boolean isOrdering = true;
            while (isOrdering) {
                System.out.println("What would you like to order?");
                System.out.println("1." + drink1.getItemName() + "- $" + drink1.getPrice());
                System.out.println("2." + drink2.getItemName() + "- $" + drink2.getPrice());
                System.out.println("3." + drink3.getItemName() + "- $" + drink3.getPrice());
                int menuSelection = sc.nextInt();
                switch (menuSelection) {
                    case 1:
                        drinkCount += cust1.addDrink(drink1);
                        tab += cust1.addDrinkCost(drink1);
                        break;
                    case 2:
                        drinkCount += cust1.addDrink(drink2);
                        tab += cust1.addDrinkCost(drink2);
                        break;
                    case 3:
                        drinkCount += cust1.addDrink(drink3);
                        tab += cust1.addDrinkCost(drink3);
                        break;
                    case 4:
                        System.out.println("Store closing. See you next business day!");
                        storeOpen = false;
                        break;
                    case 0:
                        System.out.println("Order complete. Your total is: " + tab);
                        isOrdering = false;
                        break;
                    default:
                        System.out.println("Invalid selection - please try again:");
                }
                System.out.println("Customer: " + cust1.getName() + "| Drinks purchased: " + drinkCount);
                System.out.println("You're total due is "+ tab);
                tab=0;
            }if (!storeOpen) break;
        }



    }



    }

