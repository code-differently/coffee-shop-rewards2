package org.codedifferently;

public class MenuItem {
    private String name;
    private double price;

    //Constructor
    public MenuItem(String name, double price) {
        this.name = name;
        this.price = price >= 0 ? price : 0;
    }

    //getters
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
    //setter

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }
}