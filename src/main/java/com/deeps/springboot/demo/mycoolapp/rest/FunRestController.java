package com.deeps.springboot.demo.mycoolapp.rest;

import java.time.LocalDateTime;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunRestController {

	@GetMapping("/")
	public String sayHello() {
		return "Hello World! Time on server is"+ LocalDateTime.now();
	}
	
	// expose a new endpoint for workout
	@GetMapping("/workout")
	public String getDailyWorkout() {
		return "Run 5k!";
	}
	
	@GetMapping("/fortune")
	public String getDailyfortune() {
		return "Today is your lucky day!";
	}
}
