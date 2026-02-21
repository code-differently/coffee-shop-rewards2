package org.codedifferently;

import java.util.Scanner;

public class CoffeeItem {
private String itemName;
private double price;
private static int coffeeCount = 0;
static Scanner sc = new Scanner(System.in);
    static CoffeeItem drink1 = new CoffeeItem("Sugar Cookie Latte", 8);
    static CoffeeItem drink2 = new CoffeeItem("Acai Berry Blast", 7);
    static CoffeeItem drink3 = new CoffeeItem("Henny y Horchata", 13);

   public CoffeeItem(String itemName, double price){
        this.itemName=itemName;
        this.price=price;
    }
    public CoffeeItem(){
       coffeeCount++;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public double getPrice() {
       return this.price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void showMenu(){
        System.out.println("What would you like to order?");
        System.out.println("1." + drink1.getItemName() + "- $" + drink1.getPrice());
        System.out.println("2." + drink2.getItemName() + "- $" + drink2.getPrice());
        System.out.println("3." + drink3.getItemName() + "- $" + drink3.getPrice());
    }

}
