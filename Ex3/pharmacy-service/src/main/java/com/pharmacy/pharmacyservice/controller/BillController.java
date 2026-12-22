package com.pharmacy.pharmacyservice.controller;

import com.pharmacy.pharmacyservice.dto.BillRequest;
import com.pharmacy.pharmacyservice.dto.BillResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/bill")
@RefreshScope
public class BillController {

    @Value("${pharmacy.vat-rate:10}")
    private double vatRate;

    @PostMapping
    public ResponseEntity<BillResponse> calculateBill(@RequestBody BillRequest request) {
        double subtotal;
        if (request.getSubtotal() != null) {
            subtotal = request.getSubtotal();
        } else if (request.getItems() != null && !request.getItems().isEmpty()) {
            subtotal = request.getItems().stream()
                    .mapToDouble(item -> item.getQuantity() * item.getUnitPrice())
                    .sum();
        } else {
            subtotal = 0.0;
        }

        double vatAmount = subtotal * (vatRate / 100.0);
        double totalAmount = subtotal + vatAmount;
        return ResponseEntity.ok(new BillResponse(subtotal, vatRate, vatAmount, totalAmount));
    }
}
