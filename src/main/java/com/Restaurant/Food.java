package com.Restaurant;

public class Food {

    private String name;
    private int price;

    // STEP 10.1: Constructor gets executed when AppConfig calls new Food().
    public Food(String name, int price) {

        this.name = name;
        this.price = price;

        System.out.println("Food Object Created");
    }

    // STEP 14: Returns the food name when OrderService calls getName().
    public String getName() {
        return name;
    }

    // STEP 14: Returns the food price when OrderService calls getPrice().
    public int getPrice() {
        return price;
    }
}