package com.work2win.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.work2win.model.User;
import com.work2win.repo.UserRepository;

@RestController
public class UserController {
	
	@Autowired
	private UserRepository userRepository;
	
	@PostMapping("/user")
	User createUser(@RequestBody User user) {
		return userRepository.save(user);
	}
	
	@GetMapping("/users")
	List<User> getUsers() {
		return userRepository.findAll();
	}
	
	@GetMapping("/version")
    public String getVersion() {
        return "1.0";
    }


}
