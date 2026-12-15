package com.Restaurant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

// STEP 12: ComponentScan discovers this class because of @Component.
// Spring creates and manages its object as a Bean.
@Component
public class OrderService {

    // STEP 13: @Autowired injects the existing Food Bean
    // from the Spring IoC Container into this variable.
    @Autowired
    Food food;

    public OrderService() {

        System.out.println("OrderService Created");
    }

    // STEP 19: This method executes when OrderController calls it.
    public void placeOrder() {

        System.out.println("Order Placed Successfully");

        // STEP 20: Access Food Bean's name using its getter.
        System.out.println("Food: " + food.getName());

        // STEP 21: Access Food Bean's price using its getter.
        System.out.println("Price: " + food.getPrice());

    }
}