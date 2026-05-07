/*
 * Name: iker
 * Student ID: s1574165
 * File: LoginControllerTest.java
 */
package com.bit235.springtime.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
class LoginControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldRenderLoginPage() throws Exception {
        // login page should load correctly
        mockMvc.perform(get("/login"))
                .andExpect(status().isOk())
                .andExpect(view().name("login"));
    }

    @Test
    void shouldGoToWelcomeForValidCredentials() throws Exception {
        // valid credentials should go to welcome
        mockMvc.perform(post("/login")
                        .param("username", "iker")
                        .param("password", "123"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("username", "iker"))
                .andExpect(view().name("welcome"));
    }

    @Test
    void shouldGoToErrorForInvalidCredentials() throws Exception {
        // invalid credentials should show error
        mockMvc.perform(post("/login")
                        .param("username", "wrong")
                        .param("password", "bad"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("errorMessage"))
                .andExpect(view().name("error"));
    }
}

