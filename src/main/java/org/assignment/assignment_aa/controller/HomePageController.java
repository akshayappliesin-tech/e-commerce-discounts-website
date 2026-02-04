package org.assignment.assignment_aa.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class HomePageController {

    @RequestMapping("/")
    public String homePage() {
        return "Welcome to E-Commerce Store!";
    }
}
