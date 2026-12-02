package com.ishita.app;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class OrderApplicationTest {
    @Autowired MockMvc mockMvc;

    @Test
    void statusEndpointReturnsOperational() throws Exception {
        mockMvc.perform(get("/api/v1/status"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.status").value("OPERATIONAL"));
    }

    @Test
    void healthEndpointReturnsReady() throws Exception {
        mockMvc.perform(get("/healthz"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.probe").value("READY"));
    }
}
