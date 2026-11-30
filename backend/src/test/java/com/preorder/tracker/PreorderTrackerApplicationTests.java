package com.preorder.tracker;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Full integration "smoke test": @SpringBootTest starts the WHOLE application context (all beans, H2, JPA).
 * It fails if any bean can't be created, e.g. a broken entity mapping or a missing repository.
 */
@SpringBootTest
class PreorderTrackerApplicationTests {

    @Test
    void contextLoads() {
    }
}
