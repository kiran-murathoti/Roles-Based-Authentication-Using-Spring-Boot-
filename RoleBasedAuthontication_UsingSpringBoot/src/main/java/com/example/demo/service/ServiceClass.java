package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.UserRequest;
import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.repository.RepositoryClass;


@Service
public class ServiceClass {
	@Autowired
	RepositoryClass repo;
	
    public String authUser(UserRequest userReq) {
    	User user = repo.findByName(userReq.getName()).orElse(null);
    	if(user.getPassword().equals(userReq.getPassword())) {
    		if(user.getRole() == Role.ADIMIN)
    		{
    			return "Welcome admin";
    		}
    		else {
    			return "Welcom user";
    		}
    	}
    	return null;
    }
}
