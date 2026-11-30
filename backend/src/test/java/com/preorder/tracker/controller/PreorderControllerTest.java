package com.preorder.tracker.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.preorder.tracker.dto.CreatePreorderRequest;
import com.preorder.tracker.dto.PreorderResponse;
import com.preorder.tracker.model.PreorderStatus;
import com.preorder.tracker.service.PreorderService;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

/**
 * SLICE test: @WebMvcTest starts only the web layer (this controller, @RestControllerAdvice, Jackson,
 * validation). No services, repositories or database. MockMvc sends fake HTTP requests without a real server.
 */
// TODO(test-8): @WebMvcTest(PreorderController.class)
class PreorderControllerTest {

    // TODO(test-9): @Autowired. Field injection is fine in tests; JUnit creates the test instance, not your code.
    private MockMvc mockMvc;

    // TODO(test-9): @Autowired. Use it to turn request records into JSON.
    private ObjectMapper objectMapper;

    // TODO(test-10): @MockitoBean puts a Mockito mock of PreorderService into the Spring context
    //  (it replaces the deprecated @MockBean as of Spring Boot 3.4).
    private PreorderService preorderService;

    @Test
    @Disabled("TODO(test-11)")
    void create_returns201() throws Exception {
        // given: a valid CreatePreorderRequest, and
        //   when(preorderService.create(any())).thenReturn(new PreorderResponse(1L, "Test Figure", 1L, "BBTS",
        //        new BigDecimal("100.00"), BigDecimal.ZERO, new BigDecimal("100.00"), LocalDate.now(), PreorderStatus.PENDING));
        // when/then:
        //   mockMvc.perform(post("/api/preorders")
        //                   .contentType(MediaType.APPLICATION_JSON)
        //                   .content(objectMapper.writeValueAsString(request)))
        //          .andExpect(status().isCreated())
        //          .andExpect(jsonPath("$.amountDue").value(100.00));
    }

    @Test
    @Disabled("TODO(test-12)")
    void create_withBlankItemName_returns400() throws Exception {
        // given: new CreatePreorderRequest("  ", new BigDecimal("100.00"), null, 1L)
        // then:  .andExpect(status().isBadRequest())
        //        .andExpect(jsonPath("$.fieldErrors.itemName").exists());
    }
}
