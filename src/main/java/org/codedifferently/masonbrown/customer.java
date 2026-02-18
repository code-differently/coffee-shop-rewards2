package org.codedifferently.masonbrown;
import java.util.Scanner;
public class customer {
   private String name;
   private double wallet;
   private String order;
   private int pointsearned;
   private boolean canredeem;
   private String currenttier;
   private String phonenumber;
   private boolean cangetfreedrink;


   //constructor
    public customer(String name, double wallet, String order, int pointsearned, boolean canredeem,
                    String currenttier, String phonenumber, boolean cangetfreedrink){
    this.name= name;
    this.wallet=wallet;
    this.order=order;
    this.pointsearned=pointsearned;
    this.canredeem=canredeem;
    this.currenttier = currenttier;
    this.phonenumber = phonenumber;
    this.cangetfreedrink= cangetfreedrink;
    //setters


    }public customer signupmenu() {
        Scanner scanner = new Scanner(System.in);
        String stringuserinputmenu1;
        System.out.println("Would you like to sign up and receive 10% off your purchase?");
        System.out.println("1. Yes" + "\n" + "2. No");
        stringuserinputmenu1 = scanner.nextLine();
        customer newsignup = new customer(" ", 0.0, " ", 0, false, "Bronze", " ", false);
        System.out.println("Enter your full name.");
        String newusername = newsignup.getName();
        newusername = scanner.nextLine();
        newsignup.setName(newusername);
        System.out.println("Enter your phone number");
        stringuserinputmenu1 = scanner.nextLine();
        newsignup.setPhonenumber(stringuserinputmenu1);
        System.out.println("Enter your phone number again for verification.");
        String phoneverification = scanner.nextLine();
        if (phoneverification.equals(stringuserinputmenu1)) {
            System.out.println("Signup was Successful! ");
            newsignup = new customer(newusername, 0.0, " ", 0, false, "Bronze", stringuserinputmenu1, false);
            newsignup.setPointsearned(0);
            newsignup.setCurrenttier("Bronze");




        }
    return newsignup;
    }
    public void updatetier(){
        if (pointsearned >= 5000) {
            currenttier= "Gold";
        } else if (pointsearned >=3000) {
            currenttier= "Silver";

        }else currenttier= "Bronze";
    }

    public void setAmountspent(double amountspent) {
        this.wallet = wallet;
    }

    public void setCanredeem(boolean canredeem) {
        this.canredeem = canredeem;
    }

    public void setCurrenttier(String currenttier) {
        this.currenttier = currenttier;
        updatetier();
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOrder(String order) {
        this.order = order;
    }

    public void setPointsearned(int pointsearned) {
        this.pointsearned = pointsearned;
    }

    public void setPhonenumber(String phonenumber) {
        this.phonenumber = phonenumber;
    }


    //getters

    public double getAmountspent() {
        return wallet;
    }

    public String getCurrenttier() {
        return currenttier;
    }

    public String getPhonenumber() {
        return phonenumber;
    }

    public boolean isCanredeem() {
        return canredeem;
    }

    public String getName() {
        return name;
    }

    public String getOrder() {
        return order;
    }

    public int getPointsearned() {
        return pointsearned;
    }
}
