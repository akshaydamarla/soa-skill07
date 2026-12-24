package soa.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import soa.service.UsersService;

@RestController
@RequestMapping("/users")
public class UsersController {
	
	UsersService service;

	public UsersController(UsersService service) {
		this.service = service;
	}
	
	@PostMapping("/login")
	public Object login(@RequestBody Map<String, Object> data) {
		return service.validateUser(data.get("username").toString(), data.get("password").toString());
	}
	

}
