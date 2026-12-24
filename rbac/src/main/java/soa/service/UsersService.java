package soa.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import soa.model.Users;
import soa.repository.UsersRepository;

@Service
public class UsersService {
	
	UsersRepository repository;
	JWTService JWT;

	public UsersService(UsersRepository repository,JWTService JWT) {
		this.repository = repository;
		this.JWT=JWT;
	}
	
	//validate user
	public Object validateUser(String username, String password) {
		Map<String, Object> response = new HashMap<>();
		
		try {
		Users U = repository.validateCredentials(username, password);
		if(U==null) {
			throw new Exception("Invalid Credentials");
		}
		Object token  = JWT.generateToken(U.getUsername(), U.getRole());
		response.put("Status", "Success");
		response.put("Token",token);
		
		
		}catch(Exception e) {
			response.put("Status", "Failure");
			response.put("Message", e.getMessage());
		}
		
		
		
		return response;
	}
	

}
