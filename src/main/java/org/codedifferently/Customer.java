package org.codedifferently;

import java.util.Scanner;

public class Customer {
    private String name;
    private String email;
    private int drinksPurchased;
    private static double budget;
    private static double tab;
    CoffeeItem coffee = new CoffeeItem();

    static Scanner sc = new Scanner(System.in);

    public Customer(String name, String email, int drinksPurchased){
        this.name=name;
        this.email=email;
        this.drinksPurchased=drinksPurchased;
    }
    public Customer(String name, String email){
        this.name=name;
        this.email=email;
    }
    public String getName() {
        return this.name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getDrinksPurchased() {
        return drinksPurchased;
    }

    public int addDrink(CoffeeItem coffee) {
        String itemSelected = coffee.getItemName();
        drinksPurchased++;
        if (drinksPurchased % 5 != 0) {
            tab += coffee.getPrice();
            System.out.println(itemSelected + " has been and added to cart.");
        } else {
            System.out.println("Every 5th drink is free, so this one's on us!");
            System.out.println("Your tab is: "+ tab);
        }
        return drinksPurchased;
    }
    public double addDrinkCost(CoffeeItem coffee){
    String itemSelected = coffee.getItemName();
        if (drinksPurchased % 5 != 0) {
            tab += coffee.getPrice();
        System.out.println("Your tab is: " + tab);
    } else {
        System.out.println("Every 5th drink is free, so this one's on us!");
        System.out.println("Your tab is: "+ tab);
    }return tab;
        }

    public double calcTotalCost(CoffeeItem item){
        tab=item.getPrice();
        return tab;
    }
    public static Customer greetCustomer(){
        System.out.println("Welcome to Triple C's!");
        System.out.println("Can I get a name for you order? ");
        String name = sc.nextLine();
        System.out.println("Enter your email for rewards: ");
        String email = sc.nextLine();
        return new Customer(name, email);
    }

}

