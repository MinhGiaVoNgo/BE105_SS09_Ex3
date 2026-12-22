package com.pharmacy.configserver;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PharmacyConfigServerTests {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void servesPharmacyPropertiesFromGitRepo() {
        ResponseEntity<String> response = restTemplate.getForEntity("/pharmacy-service/default", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("Nha Thuoc So 1");
        assertThat(response.getBody()).contains("19001234");
    }
}
