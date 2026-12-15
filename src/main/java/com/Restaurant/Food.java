package com.Restaurant;

public class Food {

    private String name;
    private int price;

    // STEP 9: Food constructor executes when AppConfig
    // calls new Food("Pizza", 250).
    public Food(String name, int price) {

        this.name = name;
        this.price = price;

        System.out.println("Food Object Created");
    }

    // STEP 14: Returns the food name when OrderService
    // calls getName().
    public String getName() {
        return name;
    }

    // STEP 15: Returns the food price when OrderService
    // calls getPrice().
    public int getPrice() {
        return price;
    }
}