package com.pharmacy.pharmacyservice.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class WarehouseClientService {

    private static final Logger logger = LoggerFactory.getLogger(WarehouseClientService.class);

    private final RestTemplate restTemplate;

    @Value("${warehouse.service.url:http://localhost:8085}")
    private String warehouseServiceUrl;

    public WarehouseClientService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @CircuitBreaker(name = "warehouseCB")
    @SuppressWarnings("unchecked")
    public Map<String, Object> checkWarehouseStock(String medicineCode) {
        String url = warehouseServiceUrl + "/api/v1/warehouse/stock/" + medicineCode;
        logger.info("Checking central warehouse stock at {}", url);
        return restTemplate.getForEntity(url, Map.class).getBody();
    }
}
