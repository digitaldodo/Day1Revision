package com.example.revisionday1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Route {
    @GetMapping("/")
    public String hello() {
        return "This is the first line.Super";
    }

    @GetMapping("/about")
    public String about() {
        return "This is the about page.";
    }

    @GetMapping("/contact")
    public String contact() {
        return "This is the contact page.";
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Spring Boot REST API!";
    }
}
