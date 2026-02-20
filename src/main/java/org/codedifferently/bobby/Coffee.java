package org.codedifferently.bobby;

public class Coffee {

    private String name;
    private double cost;
    private boolean isDrink;

    public Coffee(String name, double cost, boolean isDrink) {
        this.name = name;
        this.cost = cost;
        this.isDrink = isDrink;
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }

    public boolean getIsDrink() {
        return isDrink;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public void setIsDrink(boolean isDrink) {
        this.isDrink = isDrink;
    }
}
