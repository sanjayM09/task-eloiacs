package com.example.Book_Managemant.controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Book_Managemant.entity.User;
import com.example.Book_Managemant.repo.UserRepository;
import com.example.Book_Managemant.service.UserService;




@RestController
@CrossOrigin
@RequestMapping("/api")
public class UserController {
	
	@Autowired
	private UserRepository repository;
	
	
	@Autowired
	private UserService service;
	
	@GetMapping("/user/list")
	public ResponseEntity<?> getDetails() {
		try {		
				List<User> appointmentDetails = service.listAll();
				return new ResponseEntity<>(appointmentDetails, HttpStatus.OK);
		
		} catch (Exception e) {
			String errorMessage = "An error occurred while retrieving user details.";
			return new ResponseEntity<>(errorMessage, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	
	
	
	@PostMapping("/user/save")
	public ResponseEntity<?> saveAppointment(@RequestBody User user) {
		try {
			
		
			String email = user.getEmail();

			// 1. Null or empty check
			if (email == null || email.trim().isEmpty()) {
			    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Email is required.");
			}

			// 2. Email format validation (optional but good)
			if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
			    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid email format.");
			}

			// 3. Duplicate check in DB
			Optional<User> existingUser = repository.findByEmail(email);
			if (existingUser.isPresent()) {
			    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Email already exists.");
			}

			Long number = user.getPhoneNumber();

			if (number == null) {
			    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Phone number is required.");
			}

			// Convert Long → String for validation
			String phone = number.toString();

			if (phone.length() < 10 || phone.length() > 12 || !phone.matches("\\d+")) {
			    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
			            .body("Phone number must contain only digits and be between 10 and 12 digits.");
			}

			char firstDigit = phone.charAt(0);
			if (firstDigit < '6' || firstDigit > '9') {
			    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
			            .body("Phone number must start with a digit between 6 and 9 inclusive.");
			}


       	 DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
         String formattedDate = LocalDate.now().format(formatter);  
         user.setDate(LocalDate.parse(formattedDate, formatter));  
         user.setRoles("USER");
         user.setStatus(true);
         repository.save(user);
			return ResponseEntity.status(HttpStatus.OK).body("user details saved successfully.");
		} catch (Exception e) {
		    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error: " + e.getMessage());
}


	}
	
	@PutMapping("/user/status/{id}")
	public ResponseEntity<Boolean> UserStatus(@PathVariable long id) {
		try {
			User user = service.findById(id);
			if (user != null) {
				boolean currentStatus = user.isStatus();
				user.setStatus(!currentStatus);
				service.save(user);
			} else {
				return ResponseEntity.ok(false);
			}
			return ResponseEntity.ok(user.isStatus());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(false);
		}
	}

	

}
