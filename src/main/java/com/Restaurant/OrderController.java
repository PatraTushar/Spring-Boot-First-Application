package com.Restaurant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

// STEP 12: ComponentScan discovers this class.
// Spring creates and manages its object as a Bean.
@Component
public class OrderController {

    // STEP 13: Spring injects the OrderService Bean into this variable.
    @Autowired
    OrderService orderService;

    // STEP 18: This method gets called from RestaurantApplication.
    public void order() {

        // STEP 19: Calls placeOrder() inside OrderService.
        orderService.placeOrder();

    }
}