package com.mths0.javabootcampday18springbootintroexercisesolution;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RestController
public class WelcomeController {


    @GetMapping("/name")
    public String name() {
        return "My name is Mohannad Alshahrani";
    }

    @GetMapping("/age")
    public String age() {
        return "My age 24";
    }

    @GetMapping("/check/status")
    public String status() {
        return "Everything is OK";
    }

    @GetMapping("/health")
    public String health() {
        return "Server health is up and running";
    }

    @GetMapping("/names")
    public List<String> names() {
        List<String> names = new ArrayList<>();
        names.add("Mohannad");
        names.add("Thobayet");
        return names;


    }

}
