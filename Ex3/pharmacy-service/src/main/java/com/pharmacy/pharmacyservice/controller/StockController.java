package com.pharmacy.pharmacyservice.controller;

import com.pharmacy.pharmacyservice.service.WarehouseClientService;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/pharmacy/stock")
public class StockController {

    private final WarehouseClientService warehouseClientService;
    private final CircuitBreakerRegistry circuitBreakerRegistry;

    public StockController(WarehouseClientService warehouseClientService,
                           CircuitBreakerRegistry circuitBreakerRegistry) {
        this.warehouseClientService = warehouseClientService;
        this.circuitBreakerRegistry = circuitBreakerRegistry;
    }

    @GetMapping("/{medicineCode}")
    public ResponseEntity<Map<String, Object>> checkStock(@PathVariable String medicineCode) {
        return ResponseEntity.ok(warehouseClientService.checkWarehouseStock(medicineCode));
    }

    @GetMapping("/circuit-state")
    public ResponseEntity<Map<String, Object>> getCircuitState() {
        var cb = circuitBreakerRegistry.circuitBreaker("warehouseCB");
        return ResponseEntity.ok(Map.of(
                "name", cb.getName(),
                "state", cb.getState().name(),
                "failureRate", cb.getMetrics().getFailureRate()
        ));
    }
}
