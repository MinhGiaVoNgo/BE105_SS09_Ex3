package com.pharmacy.pharmacyservice.config;

import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class WarehouseResilienceConfig {

    private static final Logger logger = LoggerFactory.getLogger(WarehouseResilienceConfig.class);

    private final CircuitBreakerRegistry circuitBreakerRegistry;

    public WarehouseResilienceConfig(CircuitBreakerRegistry circuitBreakerRegistry) {
        this.circuitBreakerRegistry = circuitBreakerRegistry;
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @PostConstruct
    public void registerCircuitBreakerLogger() {
        circuitBreakerRegistry.circuitBreaker("warehouseCB")
                .getEventPublisher()
                .onStateTransition(event -> {
                    String msg = "[CircuitBreaker] warehouseCB chuyen trang thai: " + event.getStateTransition();
                    System.out.println(msg);
                    logger.warn(msg);
                });
    }
}
