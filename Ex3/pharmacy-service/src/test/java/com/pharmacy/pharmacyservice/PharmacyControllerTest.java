package com.pharmacy.pharmacyservice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class PharmacyControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void returnsBranchNameAndHotlineFromConfig() throws Exception {
        mockMvc.perform(get("/api/v1/pharmacy/info"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.branchName").value("Nha Thuoc So 1"))
                .andExpect(jsonPath("$.hotline").value("19001234"));
    }
}
