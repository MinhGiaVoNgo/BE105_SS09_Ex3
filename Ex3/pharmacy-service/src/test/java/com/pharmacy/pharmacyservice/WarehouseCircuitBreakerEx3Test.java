package com.pharmacy.pharmacyservice;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class WarehouseCircuitBreakerEx3Test {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CircuitBreakerRegistry circuitBreakerRegistry;

    @MockBean
    private RestTemplate restTemplate;

    @BeforeEach
    void resetCircuit() {
        circuitBreakerRegistry.circuitBreaker("warehouseCB").reset();
    }

    @Test
    void warehouseCircuitBreakerOpensAndFailsFast() throws Exception {
        String url = "http://localhost:8085/api/v1/warehouse/stock/PARA500";
        when(restTemplate.getForEntity(url, Map.class))
                .thenThrow(new ResourceAccessException("Connection refused: warehouse-service down"));

        CircuitBreaker cb = circuitBreakerRegistry.circuitBreaker("warehouseCB");
        assertThat(cb.getState()).isEqualTo(CircuitBreaker.State.CLOSED);

        for (int i = 0; i < 5; i++) {
            mockMvc.perform(get("/api/v1/pharmacy/stock/PARA500"))
                    .andExpect(status().isServiceUnavailable());
        }

        assertThat(cb.getState()).isEqualTo(CircuitBreaker.State.OPEN);

        // 6th call fails fast without calling RestTemplate
        mockMvc.perform(get("/api/v1/pharmacy/stock/PARA500"))
                .andExpect(status().isServiceUnavailable())
                .andExpect(jsonPath("$.message").value(org.hamcrest.Matchers.containsString("Fail-fast")));

        verify(restTemplate, times(5)).getForEntity(url, Map.class);
    }
}
