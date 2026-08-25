package com.example.Book_now.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MovieController {
       @GetMapping("/movies")
    public String hello() {
        return "Movie Ticket Booking System";
    }
}
