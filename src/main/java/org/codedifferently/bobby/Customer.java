package org.codedifferently.bobby;

public class Customer {
private String custName;
private String custEmail;
private int numberOfDrinks;

public Customer(){
this.custName = "";
this.custEmail= "";
this.numberOfDrinks = 0;


}
public Customer(String custName, String custEmail){
    this.custName = custName;
    this.custEmail = custEmail;
this.numberOfDrinks = 0;
}

public String getCustName(){
    return custName;
    }

    public String getCustEmail(){
    return custEmail;
}

public int getNumberOfDrinks(){
    return numberOfDrinks;
}


public void setCustName(String custName){
    this.custName = custName;
    }

    public void setCustEmail(String custEmail){
    this.custEmail = custEmail;
}
public void setNumberOfDrinks(int numberOfDrinks){
    this.numberOfDrinks = numberOfDrinks;
}
public void addDrink(){

    this.numberOfDrinks++;
}
public boolean rewardsEligible(){

    return numberOfDrinks>=5;
}


public void drinksReset(){
    this.numberOfDrinks = 0;
}

}

