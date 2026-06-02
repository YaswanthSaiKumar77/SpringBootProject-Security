package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SpringController {
	
	 @GetMapping("/home")
	 public String msg() {
		 
		 return "I am using Spring Security";
	 }
	

}
