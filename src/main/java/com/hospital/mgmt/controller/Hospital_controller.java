package com.hospital.mgmt.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class Hospital_controller {
	
	private String msg="hello how are you";
	 @GetMapping("/test")
    public String testController() {
        return "Patient Controller is running!";
    }
	 
	 @PostMapping("/best")
	    public String testController(String msg) {
	        return msg;
	    }
}
