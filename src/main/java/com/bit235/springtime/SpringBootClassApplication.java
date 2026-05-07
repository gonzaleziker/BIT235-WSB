/*
 * Name: iker
 * Student ID: s1574165
 * File: SpringBootClassApplication.java
 */
package com.bit235.springtime;

// for starting the app
import org.springframework.boot.SpringApplication;
// spring boot setup
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.bit235.springtime") // scans my controllers and services
public class SpringBootClassApplication {

    // main method - java looks for this to start
    public static void main(String[] args) {
        // starts spring and the web server
        SpringApplication.run(SpringBootClassApplication.class, args);
    }

}



