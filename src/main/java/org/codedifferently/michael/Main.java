package org.codedifferently.michael;

//this is the starting point of the program
import java.util.Scanner;
public class Main {

        public static void main(String[] args) {

            CoffeeItem latte = new CoffeeItem("Latte", 4.50);

            // Alex already has 4 drinks toward reward
            Customer customer = new Customer("Alex", "alex@email.com", 4);

            System.out.println("Welcome to Triple Cs!");
            System.out.println("Customer: " + customer.getName() +
                    " | Drinks toward reward: " + customer.getDrinksPurchased());

            // Customer buys a drink
            customer.addDrink();

            System.out.println(customer.getName() + " purchased a "
                    + latte.getName() + " ($" + latte.getPrice() + ").");

            // Check if reward was just reached
            if (customer.reachedReward()) {
                System.out.println("CONGRATS! Reward reached. Next drink is on us!");
            }
        }
    }




