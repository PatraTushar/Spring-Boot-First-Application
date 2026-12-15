package com.Restaurant;


public class Food {

    private String name;
    private int price;

    public Food(String name, int price) {

        this.name = name;
        this.price = price;

        System.out.println("Food Object Created");
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }
}