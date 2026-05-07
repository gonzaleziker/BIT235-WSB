/*
 * Name: iker
 * Student ID: s1574165
 * File: LoginController.java
 */
package com.bit235.springtime.controller;

// need the auth service to check login credentials
import com.bit235.springtime.service.AuthService;
// spring injects dependencies with this
import org.springframework.beans.factory.annotation.Autowired;
// marks this as a web controller
import org.springframework.stereotype.Controller;
// pass data to the html template
import org.springframework.ui.Model;
// maps GET requests to methods
import org.springframework.web.bind.annotation.GetMapping;
// maps POST requests to methods
import org.springframework.web.bind.annotation.PostMapping;
// gets values from form fields
import org.springframework.web.bind.annotation.RequestParam;

@Controller // tells spring this handles web requests
public class LoginController {

    // can't change this once it's set
    private final AuthService authService;

    @Autowired // spring will give me a service to use
    public LoginController(AuthService authService) {
        // save it so i can use it later
        this.authService = authService;
    }

    @GetMapping({"/", "/login"}) // handles GET / and /login
    public String showLoginPage() {
        // show the login form
        return "login";
    }

    @PostMapping("/login") // handles form submission
    public String processLogin(
            // gets username from the form
            @RequestParam String username,
            // gets password from the form
            @RequestParam String password,
            // object to pass data to the next page
            Model model) {

        // send username to the next page
        model.addAttribute("username", username);

        // check if login is correct
        if (authService.isValidCredentials(username, password)) {
            // show success page
            return "welcome";
        }

        // add error message
        model.addAttribute("errorMessage", "Invalid username or password. Please try again.");
        // show error page
        return "error";
    }
}


