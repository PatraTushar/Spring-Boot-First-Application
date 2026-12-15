package com.Restaurant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    @Autowired
    Food food;

    public OrderService() {

        System.out.println("OrderService Created");

    }

    public void placeOrder() {

        System.out.println("Order Placed Successfully");

        System.out.println("Food: " + food.getName());

        System.out.println("Price: " + food.getPrice());

    }
}