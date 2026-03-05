package com.exam.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.exam.Enum.Role;
import com.exam.dtos.UserRequestDTO;
import com.exam.dtos.UserResponseDTO;
import com.exam.entities.User;
import com.exam.repository.CustomerRepository;
import com.exam.repository.UserRepository;
import com.exam.repository.VendorRepository;
import com.exam.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    @Autowired
    private VendorRepository vendorRepository;
    @Autowired
    private CustomerRepository customerRepository;

    public UserServiceImpl(UserRepository userRepository,
                           ModelMapper modelMapper,PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
        this.passwordEncoder=passwordEncoder;
    }

    // ✅ Create User
    @Override
    public UserResponseDTO createUser(UserRequestDTO dto) {

        User user = modelMapper.map(dto, User.class);

        // Password hashing (example – replace with BCrypt later)
        user.setPasswordHash(passwordEncoder.encode(dto.getPassword().trim()));

        // Default values
        user.setRole(dto.getRole());
        user.setIsActive(true);

        User savedUser = userRepository.save(user);

        return modelMapper.map(savedUser, UserResponseDTO.class);
    }

    // ✅ Get User by ID
    @Override
    public UserResponseDTO getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return modelMapper.map(user, UserResponseDTO.class);
    }

    // ✅ Get All Users
    @Override
    public List<UserResponseDTO> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(user -> modelMapper.map(user, UserResponseDTO.class))
                .collect(Collectors.toList());
    }

    // ✅ Update User
    @Override
    public UserResponseDTO updateUser(Long id, UserRequestDTO dto) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Partial update (null fields ignored due to ModelMapper config)
        modelMapper.map(dto, existingUser);

        if (dto.getPassword() != null) {
            existingUser.setPasswordHash(passwordEncoder.encode(dto.getPassword().trim()));
        }

        User updatedUser = userRepository.save(existingUser);

        return modelMapper.map(updatedUser, UserResponseDTO.class);
    }

    // ✅ Soft Delete / Deactivate User
    @Override
    public void deactivateUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setIsActive(false);
        userRepository.save(user);
    }
    
    @Override
    @Transactional
    public void deleteUserByUserId(Long userId, Role serviceType) {

        // 1️⃣ Delete based on service type
        if (serviceType == Role.CUSTOMER) {
            customerRepository.deleteByUser_Id(userId);

        } else if (serviceType == Role.VENDOR) {
            vendorRepository.deleteByUser_Id(userId);
        }

        // 2️⃣ Always delete user
        userRepository.deleteById(userId);
    }

}
