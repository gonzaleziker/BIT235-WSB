/*
 * Name: iker
 * Student ID: s1574165
 * File: AuthService.java
 */
package com.bit235.springtime.service;

// spring manages services with this
import org.springframework.stereotype.Service;

@Service // lets spring inject this where needed
public class AuthService {

    // constant - the login username
    private static final String EXPECTED_USERNAME = "iker";
    // constant - the login password
    private static final String EXPECTED_PASSWORD = "123";

    // checks if username and password are correct
    public boolean isValidCredentials(String username, String password) {
        // check if username matches
        boolean usernameMatches = EXPECTED_USERNAME.equals(username);
        // check if password matches
        boolean passwordMatches = EXPECTED_PASSWORD.equals(password);
        // both have to be true to return true
        return usernameMatches && passwordMatches;
    }
}


