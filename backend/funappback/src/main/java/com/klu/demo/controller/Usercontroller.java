package com.klu.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.demo.model.User;
import com.klu.demo.service.Userservice;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "*")
public class Usercontroller {

    @Autowired
    private Userservice userservice;

    @PostMapping("/add")
    public User addUser(@RequestBody User user) {
        return userservice.addUser(user);
    }
}