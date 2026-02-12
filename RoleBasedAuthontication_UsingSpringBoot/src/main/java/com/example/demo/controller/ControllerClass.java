package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.UserRequest;
import com.example.demo.entity.User;
import com.example.demo.service.ServiceClass;

@RestController
public class ControllerClass {

	@Autowired
	ServiceClass serv;
	
	@PostMapping("/login")
	public String login(@RequestBody UserRequest userReq) {
		return serv.authUser(userReq);
	}
}
