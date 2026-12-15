package com.Restaurant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

// STEP 11: ComponentScan discovers this class because of @Component.
// Spring creates and manages the OrderService object as a Bean.
@Component
public class OrderService {

    // STEP 12: @Autowired injects the existing Food Bean
    // from the Spring IoC Container into this variable.
    @Autowired
    Food food;

    public OrderService() {

        System.out.println("OrderService Created");
    }

    // STEP 20: This method executes when OrderController
    // calls placeOrder().
    public void placeOrder() {

        System.out.println("Order Placed Successfully");

        // STEP 21: Calls getName() of the injected Food object.
        System.out.println("Food: " + food.getName());

        // STEP 22: Calls getPrice() of the injected Food object.
        System.out.println("Price: " + food.getPrice());
    }
}