package com.pharmacy.warehouseservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@SpringBootApplication
@RestController
@RequestMapping("/api/v1/warehouse")
public class WarehouseServiceApplication {

    private static final Map<String, Integer> CENTRAL_STOCK = Map.of(
            "PARA500", 500,
            "VITC1000", 300,
            "AMOX500", 200
    );

    public static void main(String[] args) {
        SpringApplication.run(WarehouseServiceApplication.class, args);
    }

    @GetMapping("/stock/{medicineCode}")
    public ResponseEntity<Map<String, Object>> getCentralStock(@PathVariable String medicineCode) {
        int quantity = CENTRAL_STOCK.getOrDefault(medicineCode.toUpperCase(), 100);
        return ResponseEntity.ok(Map.of(
                "medicineCode", medicineCode.toUpperCase(),
                "centralQuantity", quantity,
                "source", "CENTRAL_WAREHOUSE",
                "availableForSale", quantity > 0
        ));
    }
}
