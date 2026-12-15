package com.Restaurant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

// STEP 1: @SpringBootApplication marks this as the main configuration class.
// It combines @SpringBootConfiguration, @EnableAutoConfiguration
// and @ComponentScan.
@SpringBootApplication
public class RestaurantApplication {

    public static void main(String[] args) {

        // STEP 2: JVM starts execution from main().

        // STEP 3: SpringApplication.run() is called.
        // RestaurantApplication.class tells Spring Boot which class
        // contains the main application configuration.
        // args passes command-line arguments.
        //
        // STEP 4: Spring Boot processes @SpringBootApplication.
        // @ComponentScan discovers AppConfig, OrderService and OrderController.
        // @EnableAutoConfiguration configures the application based on dependencies.
        // @SpringBootConfiguration identifies the main configuration class.
        //
        // STEP 5: Spring creates and prepares the ApplicationContext (IoC Container).
        //
        // STEP 6: Spring processes the discovered configuration classes
        // and creates the required Beans.
        //
        // STEP 7: After Bean creation and dependency injection,
        // SpringApplication.run() returns the ApplicationContext.

        ApplicationContext context =
                SpringApplication.run(RestaurantApplication.class, args);

        // STEP 15: Execution comes back here after Spring Boot startup.

        // STEP 16: Get the already-created OrderController Bean
        // from the Spring IoC Container.
        OrderController controller =
                context.getBean(OrderController.class);

        // STEP 17: Call the order() method of OrderController.
        controller.order();

    }
}