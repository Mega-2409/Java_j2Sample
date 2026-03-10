package com.wipro.springsecuritybcrypt.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.springsecuritybcrypt.dto.AuthRequest;
import com.wipro.springsecuritybcrypt.entity.UserInfo;
import com.wipro.springsecuritybcrypt.service.JwtService;
import com.wipro.springsecuritybcrypt.service.UserService;

@RestController
@RequestMapping("/users")
public class UserRestController {

	@Autowired
	UserService service;

	@Autowired
	JwtService jwtService;

	@Autowired
	AuthenticationManager authenticationManager;

	Logger logger = LoggerFactory.getLogger(UserRestController.class);

	@PostMapping("/registration/new")
	public String addNewUser(@RequestBody UserInfo userInfo) {
		return service.addUser(userInfo);
	}

	@PostMapping("/login/authenticate")
	public ResponseEntity<?> authenticateAndGetToken(@RequestBody AuthRequest authRequest) {

	    Authentication authentication = authenticationManager.authenticate(
	            new UsernamePasswordAuthenticationToken(
	                    authRequest.getUsername(),
	                    authRequest.getPassword()
	            )
	    );

	    if (authentication.isAuthenticated()) {

	        String token = jwtService.generateToken(authRequest.getUsername());

	        logger.info("Generated Token: {}", token);

	        return ResponseEntity.ok(token);
	    }

	    return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
	            .body("Invalid username or password");
	
	

	

	}

}