package com.preorder.tracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point. Already complete: the app can't start without it.
 *
 * Be ready to explain: @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan.
 * Component scan only looks in this package and its sub-packages, which is why every class lives
 * under com.preorder.tracker.
 */
@SpringBootApplication
public class PreorderTrackerApplication {

    public static void main(String[] args) {
        SpringApplication.run(PreorderTrackerApplication.class, args);
    }
}
