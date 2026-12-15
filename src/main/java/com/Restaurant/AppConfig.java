package com.Restaurant;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// STEP 6: Spring discovers and processes this class
// because it is annotated with @Configuration.
@Configuration
public class AppConfig {

    // STEP 7: Spring processes @Bean and executes
    // this method to obtain the Food object.
    @Bean
    public Food food() {

        // STEP 8: Create the Food object by calling its constructor.
        return new Food("Pizza", 250);

        // STEP 10: The returned Food object is registered
        // inside the Spring IoC Container as a Bean.
    }
}