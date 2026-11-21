package com.example.restservice;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// Defines this class as a REST controller.
@RestController
// All endpoints in this class start with /service.
@RequestMapping("/service")
public class RestService {

    // TASK 1: Basic GET endpoint (without a parameter).
    // URL: http://localhost:8080/service
    @GetMapping
    public String getText() {
        // Return a simple welcome message.
        return "Welcome to RESTful Web Services!";
    }

    // TASK 2: GET endpoint using a query parameter.
    // URL: http://localhost:8080/service/time?name=Mary
    @GetMapping("/time")
    public String getTime(@RequestParam("name") String name) {
        // Get the current server date and time.
        String serverTime = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")
        );
        // Return a personalised message with the name and server time.
        return "Hello " + name + "! Server Time is: " + serverTime;
    }
}
