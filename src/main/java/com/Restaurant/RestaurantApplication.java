package com.Restaurant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

// STEP 3: Spring Boot processes this annotation when run() is called.
// It combines @SpringBootConfiguration, @EnableAutoConfiguration
// and @ComponentScan.
@SpringBootApplication
public class RestaurantApplication {

    public static void main(String[] args) {

        // STEP 1: JVM starts execution from the main() method.

        // STEP 2: SpringApplication.run() starts the Spring Boot application.
        // RestaurantApplication.class tells Spring Boot which class
        // contains the @SpringBootApplication annotation and should be used to start the application.
        // args passes command-line arguments.

        // STEP 3: Spring Boot processes @SpringBootApplication.
        // @SpringBootConfiguration identifies the configuration class.
        // @EnableAutoConfiguration enables automatic configuration.
        // @ComponentScan scans the package and its subpackages
        // to discover Spring-managed components.

        // STEP 4: Spring prepares the IoC Container (ApplicationContext).

        // STEP 5 onwards: Spring discovers configuration classes,
        // creates Beans and injects their dependencies.


        // Note:
        // Inside SpringApplication.run(), we pass the class that contains the @SpringBootApplication annotation.

        ApplicationContext context =
                SpringApplication.run(RestaurantApplication.class, args);

        // STEP 16: SpringApplication.run() returns ApplicationContext
        // after the application context has been initialized.

        // STEP 17: Retrieve the already-created OrderController Bean
        // from the Spring IoC Container.
        OrderController controller =
                context.getBean(OrderController.class);

        // STEP 18: Call the order() method.
        controller.order();
    }
}





// @EnableAutoConfiguration:
//
// It is an annotation in Spring Boot that automatically configures
// our application based on the dependencies available in the classpath.
//
// Example:
// Suppose we add the spring-boot-starter-web dependency
// in our pom.xml.
//
// When we run our Spring Boot application, @EnableAutoConfiguration
// checks the dependencies available in our project.
//
// It identifies that the Spring Web dependencies are present.
//
// Based on these dependencies, Spring Boot automatically configures
// the required web-related components.
//
// For example:
// 1. DispatcherServlet
// 2. Embedded Tomcat Server
// 3. Spring MVC configuration
//
// DispatcherServlet acts as the front controller that receives
// incoming HTTP requests and forwards them to the appropriate handler.
//
// Embedded Tomcat allows us to run our Spring Boot web application
// without installing an external Tomcat server.
//
// So, we don't need to configure all these components manually.
//
// NOTE:
// @EnableAutoConfiguration is already included inside
// @SpringBootApplication.
//
// @SpringBootApplication combines three annotations:
// 1. @SpringBootConfiguration
// 2. @EnableAutoConfiguration
// 3. @ComponentScan



//@ComponentScan :-
//@ComponentScan tells Spring Boot to scan packages to find classes annotated with
// Spring annotations such as @Component, @Service, @Repository and @Controller, so that Spring can manage them as beans.


// @Configuration tells Spring that this class contains bean definitions.
// Spring looks for methods annotated with @Bean, and the objects returned by those methods are registered and managed inside the IoC container as beans.
// Spring also manages their dependencies and lifecycle.