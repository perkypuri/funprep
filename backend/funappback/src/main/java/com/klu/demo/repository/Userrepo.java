package com.klu.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klu.demo.model.User;

@Repository
public interface Userrepo extends JpaRepository<User, Long> {

}