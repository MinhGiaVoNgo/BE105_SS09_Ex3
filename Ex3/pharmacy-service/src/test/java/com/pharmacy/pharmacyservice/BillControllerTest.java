package com.pharmacy.pharmacyservice;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pharmacy.pharmacyservice.dto.BillRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class BillControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void calculatesBillWithConfiguredVatRate() throws Exception {
        BillRequest request = new BillRequest(null, List.of(
                new BillRequest.BillItem("Paracetamol 500mg", 2, 50000),
                new BillRequest.BillItem("Vitamin C", 1, 100000)
        ));

        mockMvc.perform(post("/api/v1/bill")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.subtotal").value(200000.0))
                .andExpect(jsonPath("$.vatRate").value(8.0))
                .andExpect(jsonPath("$.vatAmount").value(16000.0))
                .andExpect(jsonPath("$.totalAmount").value(216000.0));
    }

    @Test
    void actuatorRefreshEndpointIsExposed() throws Exception {
        mockMvc.perform(post("/actuator/refresh"))
                .andExpect(status().isOk());
    }
}
