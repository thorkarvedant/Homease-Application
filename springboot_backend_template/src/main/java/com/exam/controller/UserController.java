package com.exam.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.exam.Enum.Role;
import com.exam.dtos.UserRequestDTO;
import com.exam.dtos.UserResponseDTO;
import com.exam.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
//@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Create User
    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(
            @Valid @RequestBody UserRequestDTO dto) {
        return new ResponseEntity<>(
                userService.createUser(dto),
                HttpStatus.CREATED
        );
    }

    // Get User by ID
    @GetMapping(value="/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                userService.getUserById(id)
        );
    }

    // Get All Users
    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        return ResponseEntity.ok(
                userService.getAllUsers()
        );
    }

    // Update User
    @PutMapping(value="/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserRequestDTO dto) {
        return ResponseEntity.ok(
                userService.updateUser(id, dto)
        );
    }

    // Deactivate User
    @DeleteMapping(value="/{id}")
    public ResponseEntity<String> deactivateUser(
            @PathVariable Long id) {
        userService.deactivateUser(id);
        return ResponseEntity.ok("User deactivated successfully");
    }
    
    @DeleteMapping(value="/delete")
    public ResponseEntity<String> deleteUserByUserId(
            @RequestParam Long userId,
            @RequestParam String role) {
    	
    	System.out.println("DELETE HIT: userId=" + userId + ", role=" + role);

        userService.deleteUserByUserId(userId, Role.valueOf(role.toUpperCase()));

        return ResponseEntity.ok("User deleted successfully");
    }

}
