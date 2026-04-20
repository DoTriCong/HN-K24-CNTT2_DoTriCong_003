package com.restaurant.hackathon.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DefaultController {
    @GetMapping("/")
    public String redirectToCourses() {
        return "redirect:/courses";
    }
}

