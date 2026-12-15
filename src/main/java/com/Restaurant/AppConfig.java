package com.Restaurant;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// STEP 8: Spring processes @Configuration.
// It identifies this class as a source of Bean definitions.
@Configuration
public class AppConfig {

    // STEP 9: Spring processes @Bean.
    // It executes this method to obtain the Food object.
    @Bean
    public Food food() {

        // STEP 10: Creates the Food object by calling its constructor.
        return new Food("Pizza", 250);

        // STEP 11: The returned Food object is registered
        // inside the Spring IoC Container as a Bean.
    }
}