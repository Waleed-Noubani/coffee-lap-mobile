package com.example.sec_3_listview_app.dataaccess;

import java.util.ArrayList;
import java.util.List;

public class DrinkDA {
    private List<Drink> drinks = new ArrayList<Drink>();

    public DrinkDA(){
        drinks.add(new Drink("Americano", 12 , "hot"));
        drinks.add(new Drink("Ice Coffee", 14 , "cold"));
        drinks.add(new Drink("Tea", 8 , "cold"));
        drinks.add(new Drink("Latte", 12 , "hot"));
        drinks.add(new Drink("Hot Chocolate", 16 , "hot"));
        drinks.add(new Drink("Americano", 12 , "hot"));
        drinks.add(new Drink("Ice Coffee", 14 , "cold"));
        drinks.add(new Drink("Tea", 8 , "cold"));
        drinks.add(new Drink("Latte", 12 , "hot"));
        drinks.add(new Drink("Hot Chocolate", 16 , "hot"));
        drinks.add(new Drink("Americano", 12 , "hot"));
        drinks.add(new Drink("Ice Coffee", 14 , "cold"));
        drinks.add(new Drink("Tea", 8 , "cold"));
        drinks.add(new Drink("Latte", 12 , "hot"));
        drinks.add(new Drink("Hot Chocolate", 16 , "hot"));
        drinks.add(new Drink("Americano", 12 , "hot"));
        drinks.add(new Drink("Ice Coffee", 14 , "cold"));
        drinks.add(new Drink("Tea", 8 , "cold"));
        drinks.add(new Drink("Latte", 12 , "hot"));
        drinks.add(new Drink("Hot Chocolate", 16 , "hot"));

    }
    public List<Drink> getDrinks(){
        return drinks;
    }
}
