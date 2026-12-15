package com.Restaurant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

// STEP 13: ComponentScan discovers this class because of @Component.
// Spring creates and manages the OrderController object as a Bean.
@Component
public class OrderController {

    // STEP 14: @Autowired injects the OrderService Bean
    // from the Spring IoC Container.
    @Autowired
    OrderService orderService;

    // STEP 19: This method executes when main() calls controller.order().
    public void order() {

        // STEP 20: Calls placeOrder() inside OrderService.
        orderService.placeOrder();
    }
}