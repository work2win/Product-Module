package com.work2win;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.work2win.repo.UserRepository;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.spring.CucumberContextConfiguration;

@SpringBootTest
@CucumberContextConfiguration
public class UsersSteps {
	
	@Autowired
	private UserRepository userRepository;
	
	@When("the client calls /users")
	public void meth1() {
		System.out.println("1");
		userRepository.findAll();
	}
	
	@Then("the client receives status code of 200")
	public void meth2() {
		System.out.println("1");
	}
	
	@Then("the client receives all user info")
	public void meth3() {
		System.out.println("1");
	}

	
}
