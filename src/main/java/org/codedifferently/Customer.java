package org.codedifferently;

public class Customer {

    //customer info
    private String name;
    private String phoneNumber;
    private int drinksPurchased;


    //constructor
    public Customer(String name, String phoneNumber){
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.drinksPurchased = 0;
    }
    //drink count
    public void addDrink() {
        drinksPurchased++;
    }
    //redeem drink if applicable
    public boolean hasFreeDrink(){
        return drinksPurchased >= 5;
    }
    //reset reward counter
    public void redeemFreeDrink(){
        if (hasFreeDrink()){
            drinksPurchased = 0;
        }

    }

    public int getDrinksPurchased() {
        return drinksPurchased;
    }

    //getters
    public String getName(){
        return name;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    //setters
    public void setName(String name){
        this.name = name;
    }

    public void setPhoneNumber(String PhoneNumber){
        this.phoneNumber = phoneNumber;
    }


}
