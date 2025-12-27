package com.example.ollamadoclingfaiss.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class QueryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void query() throws Exception {
        mockMvc.perform(post("/api/query")
                .contentType("application/json")
                .content("{\"query\": \"test\"}"))
                .andExpect(status().isOk());
    }

    // @Test
    // void search() throws Exception {
    //     mockMvc.perform(post("/api/search")
    //             .contentType("application/json")
    //             .content("{\"query\": \"test\"}"))
    //             .andExpect(status().isOk());
    // }
}
