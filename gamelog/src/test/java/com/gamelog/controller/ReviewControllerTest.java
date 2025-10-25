package com.gamelog.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@SpringBootTest
@AutoConfigureMockMvc
public class ReviewControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    @WithMockUser(username = "john111")
    public void testPostRating() throws Exception{
        String postJson = "{\"review\": \"Review\",\"gameId\": 1}";

        ResultActions resultActions = mockMvc.perform(post("/api/reviews")
                .contentType(MediaType.APPLICATION_JSON)
                .content(postJson));

        resultActions.andExpect(status().isCreated());
    }

    @Test
    @WithMockUser(username = "john111")
    public void testPostEmptyRating() throws Exception{

        ResultActions resultActions = mockMvc.perform(post("/api/reviews")
                .contentType(MediaType.APPLICATION_JSON)
                .content(""));

        resultActions.andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser
    public void testGetReview() throws Exception{
        ResultActions resultActions = mockMvc.perform(get("/api/reviews/{id}", 2));

        resultActions.andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.review").value("Review"))
                .andExpect(jsonPath("$.gameId").value(1));
    }


}
