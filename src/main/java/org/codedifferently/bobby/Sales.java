package org.codedifferently.bobby;

public class Sales {
    private int drinksSold = 0;
    private double totalRevenue = 0.0;
    private int totalCustomers = 0;

    public void soldDrink(){

        drinksSold++;
    }

public void newCustomer(){
        totalCustomers++;
}
public void addCost(double amount){

       totalRevenue += amount;
}

public int getDrinksSold(){
        return drinksSold;
}

public int getTotalCustomers(){
        return totalCustomers;
}

public double getTotalRevenue(){
        return totalRevenue;
}
}