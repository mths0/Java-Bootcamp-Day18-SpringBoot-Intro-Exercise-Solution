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

    // returns all available bootcamps in the academy
    @GetMapping("/tuwaiq/bootcamps")
    public List<String> bootcamps() {
        List<String> bootcamps = new ArrayList<>();
        bootcamps.add("Spring boot");
        bootcamps.add("Mechatronic");
        bootcamps.add("Drones");
        return bootcamps;
    }

    // returns all students from drones bootcamp
    @GetMapping("/tuwaiq/bootcamps/Drones")
    public List<String> students() {
        List<String> students = new ArrayList<>();
        students.add("Mohannad");
        students.add("Khalid");
        students.add("Omar");
        return students;
    }

    // returns all instructors tuwaiq academy
    @GetMapping("/tuwaiq/teachers")
    public List<String> teachers() {
        List<String> teachers = new ArrayList<>();
        teachers.add("Majd");
        teachers.add("Fajr");
        return teachers;
    }

    // returns all restaurants in tuwaiq academy
    @GetMapping("/tuwaiq/restaurants")
    public List<String> restaurants() {
        List<String> restaurants = new ArrayList<>();
        restaurants.add("Subway");
        restaurants.add("TeaRoud");
        restaurants.add("Coffee");
        return restaurants;
    }

    // checks the Wi-Fi condition in tuwaiq academy
    @GetMapping("/tuwaiq/wifi/status")
    public String wifiStatus() {
        return "Up and running";
    }

    // returns all available Wi-Fi networks in the academy
    @GetMapping("/tuwaiq/network")
    public List<String> network() {
        List<String> networks = new ArrayList<>();
        networks.add("Students-wifi");
        networks.add("Teacher-wifi");
        networks.add("Mohannad-personal");
        return networks;
    }

    // returns all available classrooms in the academy
    @GetMapping("/tuwaiq/classroom")
    public List<String> classroom() {
        List<String> classroom = new ArrayList<>();
        classroom.add("A1-1");
        classroom.add("B2-1");
        classroom.add("C3-4");
        return classroom;
    }


}
