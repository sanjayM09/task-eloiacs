package com.example.Book_Managemant.login;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Book_Managemant.config.JwtUtils;
import com.example.Book_Managemant.entity.User;
import com.example.Book_Managemant.repo.UserRepository;


@RestController
@CrossOrigin
public class LoginController {
	
	@Autowired
	private UserRepository repository;

	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private  JwtUtils jwtUtil;
	
	@PostMapping("/login")
	public ResponseEntity<?> processLogin(@RequestBody LoginRequest loginRequest) {

	    String email = loginRequest.getEmail();
	    String number = loginRequest.getPhoneNumber();

	    Optional<User> optionalUser = repository.findByEmail(email);

	    if (optionalUser.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User not found");
	    }

	    User user = optionalUser.get();

	    if (email == null || email.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid email");
	    }
	    
	    if (number == null || number.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid number");
	    }

	    if (!user.isStatus()) {
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User is inactive");
	    }

	    // ✅ Generate JWT token
	    String token = jwtUtil.generateToken(user.getEmail());

	    // ✅ Return user details + token
	    Map<String, Object> userDetails = getUserDetails(user, token);
	    return ResponseEntity.ok(userDetails);
	}

	
		

			private Map<String, Object> getUserDetails(User user, String token) {
			    List<Map<String, Object>> userDetails = repository.getManagerDetailsById(user.getUserId());

			    Map<String, List<Map<String, Object>>> userGroupMap =
			            userDetails.stream().collect(Collectors.groupingBy(action -> action.get("id").toString()));

			    Map<String, Object> userDetailsMap = new HashMap<>();

			    for (Entry<String, List<Map<String, Object>>> userLoop : userGroupMap.entrySet()) {
			        Map<String, Object> userMap = new HashMap<>();

			        userMap.put("id", userLoop.getKey());
			        userMap.put("name", userLoop.getValue().get(0).get("email"));
			        userMap.put("phone_number", userLoop.getValue().get(0).get("phone_number"));
			        userMap.put("roles", userLoop.getValue().get(0).get("roles"));
			        userMap.put("token", token); // ✅ Add token to response
			        userDetailsMap.putAll(userMap);
			    }

			    return userDetailsMap;
			}


			private ResponseEntity<String> createLoginFailedResponse() {
				Map<String, Object> response = new HashMap<>();
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Login Failed ");
			}
			private int generateRandomNumber() {
				Random random = new Random();
				return random.nextInt(1000000);
			}

}

