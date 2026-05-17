package com.klu.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.repository.UsersRepository;

@Service
public class UsersManager {
	@Autowired
	UsersRepository ur;
	@Autowired
	JWTManager JM;
	public String addUser(Users U) {
		if(ur.validateEmail(U.getEmail())>0)
			return "Email Already Exist";
//		 this line of code saves the new user
		ur.save(U);
		return "User addedd successfully";
	}
	
	public String login(String email, String password) {
		if(ur.validateCredentials(email,password)>0) {
			String token = JM.generateToken(email);
			return "200::" +token;
		}
		
		return "401:: Invalid credentials";
	}
	
	public String getFullname(String token) {
		String email=JM.validateToken(token);
		if(email.compareTo("401")==0)
			return "401::Token Expired";
		Users U=ur.findById(email).get();
		return U.getFullname();
	}
	
	
}
