package com.example.sec_3_listview_app.dataaccess;

import androidx.annotation.NonNull;

public class Drink {
    private String name;
    private double price;
    private String state ;
    public Drink(String name, double price , String state) {
        this.name = name;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    @NonNull
    @Override
    public String toString() {

        return name + ", Price: " + price + "State: " + state;
    }
}
