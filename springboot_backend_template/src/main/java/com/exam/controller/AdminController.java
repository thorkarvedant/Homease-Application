package com.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exam.dtos.LoginRequestDTO;
import com.exam.dtos.LoginResponseDTO;
import com.exam.entities.User;
import com.exam.repository.UserRepository;
import com.exam.util.JwtUtil;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

	@Autowired
	private JwtUtil jwtUtil;
    private final UserRepository userRepository;

    public AdminController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping(
    	    value = "/login",
    	    consumes = "application/json",
    	    produces = "application/json"
    	)
    public ResponseEntity<?> login(@RequestBody LoginRequestDTO dto) {

        User user = userRepository.findByEmail(dto.getEmail().trim())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!user.getPasswordHash().equals(dto.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        if (!user.getRole().name().equals("ADMIN")) {
            throw new RuntimeException("Access denied");
        }

        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid credentials");
        }

        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name()
        );

        return ResponseEntity.ok(new LoginResponseDTO(
                token,
                user.getRole().name()
        ));

    }
}
