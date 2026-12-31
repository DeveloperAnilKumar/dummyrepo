package com.test.app;

import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class Test {

	@GetMapping("/hello")
	public String hello() {
		return "Hello, Spring Boot!";
	}

	@GetMapping("/user/{id}")
	public String getUser(@PathVariable Long id) {
		return "User ID: " + id;
	}

	@PostMapping("/user")
	public String createUser(@RequestBody Map<String, Object> request) {
		return "User Created: " + request;
	}

	@PutMapping("/user/{id}")
	public String updateUser(@PathVariable Long id, @RequestBody Map<String, Object> request) {

		return "User Updated: " + id + " Data: " + request;
	}

	@DeleteMapping("/user/{id}")
	public String deleteUser(@PathVariable Long id) {
		return "User Deleted: " + id;
	}
	
	public String test1 () {
		return "test";
	}
	
	public String test2 () {
		return "test";
	}
	public String test3 () {
		return "test";
	}
}
