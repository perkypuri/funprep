package com.klu.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.demo.model.User;
import com.klu.demo.repository.Userrepo;

@Service
public class Userserviceimpl implements Userservice {

    @Autowired
    private Userrepo userepo;

    @Override
    public User addUser(User user) {
        return userepo.save(user);
    }
}