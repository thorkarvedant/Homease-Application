package com.exam.service.impl;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.exam.Enum.Area;
import com.exam.Enum.Role;
import com.exam.dtos.CustomerCreateRequestDTO;
import com.exam.dtos.CustomerResponseDTO;
import com.exam.entities.Customer;
import com.exam.entities.User;
import com.exam.repository.UserRepository;
import com.exam.service.CustomerService;
import com.exam.util.JwtUtil;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Autowired  //Automatic DI
    private JwtUtil jwtUtil;

    //constructor based DI
    public CustomerServiceImpl(UserRepository userRepository,
                               PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public CustomerResponseDTO createCustomer(CustomerCreateRequestDTO dto) {

        if (userRepository.existsByEmail(dto.getEmail().trim())) {
            throw new RuntimeException("Email already registered");
        }

        User user = User.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail().trim())
                .passwordHash(passwordEncoder.encode(dto.getPassword().trim()))
                .phone(dto.getPhone())
                .address(dto.getAddress())
                .role(Role.CUSTOMER)
                .area(Area.valueOf(dto.getArea().toUpperCase()))
                .isActive(true)
                .build();

        Customer customer = Customer.builder()
                .user(user)
                .phone(dto.getPhone())
                .address(dto.getAddress())
                .area(Area.valueOf(dto.getArea().toUpperCase()))
                .isActive(true)
                .build();

        user.setCustomer(customer); //we set customer here because earlier customer was not ready and here we haven't used builder

        User savedUser = userRepository.save(user);
        Customer savedCustomer = savedUser.getCustomer();

        return CustomerResponseDTO.builder()
                .id(savedCustomer.getId())
                .userId(savedUser.getId())
                .fullName(savedUser.getFullName())
                .email(savedUser.getEmail())
                .phone(savedUser.getPhone())
                .address(savedUser.getAddress())
                .area(savedUser.getArea().name())   // ✅ FIX
                .isActive(savedUser.getIsActive())
                .build();
    }

    @Override
    public CustomerResponseDTO login(String email, String password) {

        User user = userRepository.findByEmail(email.trim())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!user.getPasswordHash().equals(password)) {
            throw new RuntimeException("Invalid credentials");
        }

        Customer customer = user.getCustomer();
        
        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name()
        );

        return CustomerResponseDTO.builder()
                .id(customer.getId())
                .userId(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .address(user.getAddress())
                .area(user.getArea().name())        // ✅ FIX
                .isActive(user.getIsActive())
                .token(token)
                .role(user.getRole().name())
                .build();
    }

    @Override
    public CustomerResponseDTO updateCustomer(Long customerId, CustomerCreateRequestDTO dto) {

        User user = userRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        if (user.getRole() != Role.CUSTOMER) {
            throw new RuntimeException("Invalid customer");
        }

        user.setFullName(dto.getFullName());
        user.setPhone(dto.getPhone());
        user.setAddress(dto.getAddress());
        user.setArea(Area.valueOf(dto.getArea().toUpperCase()));

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            user.setPasswordHash(passwordEncoder.encode(dto.getPassword().trim()));
        }

        Customer customer = user.getCustomer();
        customer.setPhone(dto.getPhone());
        customer.setAddress(dto.getAddress());
        customer.setArea(Area.valueOf(dto.getArea().toUpperCase()));

        User updatedUser = userRepository.save(user);

        return CustomerResponseDTO.builder()
                .id(updatedUser.getCustomer().getId())
                .userId(updatedUser.getId())
                .fullName(updatedUser.getFullName())
                .email(updatedUser.getEmail())
                .phone(updatedUser.getPhone())
                .address(updatedUser.getAddress())
                .area(updatedUser.getArea().name()) // ✅ FIX
                .isActive(updatedUser.getIsActive())
                .build();
    }

    @Override
    public void deleteCustomer(Long customerId) {

        User user = userRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        if (user.getRole() != Role.CUSTOMER) {
            throw new RuntimeException("Invalid customer");
        }

        userRepository.delete(user);
    }
}
