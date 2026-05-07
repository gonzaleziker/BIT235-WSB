/*
 * Name: iker
 * Student ID: s1574165
 * File: AuthServiceTest.java
 */
package com.bit235.springtime.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AuthServiceTest {

    private final AuthService authService = new AuthService();

    @Test
    void validCredentialsShouldPass() {
        // expected admin credentials
        assertTrue(authService.isValidCredentials("iker", "123"));
    }

    @Test
    void invalidCredentialsShouldFail() {
        // random credentials should fail
        assertFalse(authService.isValidCredentials("wrong", "bad"));
    }
}

