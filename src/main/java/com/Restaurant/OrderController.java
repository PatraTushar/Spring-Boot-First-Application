package com.Restaurant;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderController {

    @Autowired
    OrderService service;

    public OrderController() {

        System.out.println("OrderController Created");

    }

    public void order() {

        service.placeOrder();

    }
}
