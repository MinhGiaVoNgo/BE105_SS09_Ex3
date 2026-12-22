package com.pharmacy.pharmacyservice.controller;

import com.pharmacy.pharmacyservice.entity.Medicine;
import com.pharmacy.pharmacyservice.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/pharmacy")
public class PharmacyController {

    private final MedicineRepository medicineRepository;

    @Value("${app.branch-name:Nha Thuoc Mac Dinh}")
    private String branchName;

    @Value("${app.hotline:19000000}")
    private String hotline;

    public PharmacyController(MedicineRepository medicineRepository) {
        this.medicineRepository = medicineRepository;
    }

    @GetMapping("/info")
    public ResponseEntity<Map<String, String>> getBranchInfo() {
        return ResponseEntity.ok(Map.of(
                "branchName", branchName,
                "hotline", hotline
        ));
    }

    @GetMapping("/medicines")
    public ResponseEntity<List<Medicine>> getAllMedicines() {
        return ResponseEntity.ok(medicineRepository.findAll());
    }

    @PostMapping("/medicines")
    public ResponseEntity<Medicine> createMedicine(@RequestBody Medicine medicine) {
        return ResponseEntity.status(HttpStatus.CREATED).body(medicineRepository.save(medicine));
    }
}
