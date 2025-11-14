package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.loginentity;
import com.example.demo.repository.loginrepository;

@RestController

public class logincontroller {
	@Autowired
	private loginrepository repo;

	@PostMapping("/register")
	public String register(@RequestBody loginentity login) {
	    if (repo.findByEmail(login.getEmail()) != null) {
	        return " Email already registered!";
	    }
	    repo.save(login);
	    return " Login registered successfully!";
	}

	@PostMapping("/login")
	public String login(@RequestBody loginentity loginUser) {
	    loginentity login = repo.findByEmail(loginUser.getEmail());
	    if (login == null) {
	        return "Login not found!";
	    }
	    if (!login.getPassword().equals(loginUser.getPassword())) {
	        return "Invalid password!";
	    }
	    return "Login successful!";
	}

	}