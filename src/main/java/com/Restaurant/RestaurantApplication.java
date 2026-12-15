package com.Restaurant;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class RestaurantApplication {

    public static void main(String[] args) {

        ApplicationContext context =
                SpringApplication.run(RestaurantApplication.class, args);

        OrderController controller =
                context.getBean(OrderController.class);

        controller.order();

    }
}