package com.exam.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

//import jakarta.transaction.Transactional;

import org.springframework.transaction.annotation.Transactional;

import com.exam.Enum.Area;
import com.exam.Enum.Role;
import com.exam.Enum.ServiceType;
import com.exam.dtos.VendorCreateRequestDTO;
import com.exam.dtos.VendorResponseDTO;
import com.exam.entities.User;
import com.exam.entities.Vendor;
import com.exam.repository.UserRepository;
import com.exam.repository.VendorRepository;
import com.exam.service.VendorService;
import com.exam.util.JwtUtil;

@Service
@Transactional
public class VendorServiceImpl implements VendorService {

    private final VendorRepository vendorRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;

    public VendorServiceImpl(VendorRepository vendorRepository,
                             UserRepository userRepository,PasswordEncoder passwordEncoder) {
        this.vendorRepository = vendorRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // 1️⃣ Create Vendor
    @Override
    public String createVendor(VendorCreateRequestDTO dto) {
    	
        User user = User.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail().trim())
                .passwordHash(passwordEncoder.encode(dto.getPassword().trim()))
                .phone(dto.getPhone())
                .address(dto.getShop_address())
                .role(Role.VENDOR)
                .area(Area.valueOf(dto.getArea().toUpperCase()))
                .isActive(true)
                .build();

        System.out.println("CUSTOMER REGISTER DTO = " + dto.getFullName());
        
        Vendor vendor = Vendor.builder()
                .user(user)
                .serviceType(dto.getServiceType())
                .isAvailable(true)
                .ratingAvg(BigDecimal.ZERO)
                .ratingCount(0)
                .isActive(true)
                .area(Area.valueOf(dto.getArea().toUpperCase()))
                .shop_address(dto.getShop_address())
                .service_price(dto.getService_price())
                .build();

        user.setVendor(vendor);

        User savedUser = userRepository.save(user);

        Vendor savedVendor = savedUser.getVendor();

        return "Vendor Created succfully";
    }



    // 2️⃣ Get Vendor by ID
    @Override
    public VendorResponseDTO getVendorById(Long id) {

        Vendor vendor = vendorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        return mapToResponse(vendor);
    }

    // 3️⃣ Get All Vendors
    @Override
    public List<VendorResponseDTO> getAllVendors() {

        return vendorRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // 4️⃣ Update Availability
    @Override
    public VendorResponseDTO updateAvailability(Long vendorId, Boolean isAvailable) {

        Vendor vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        vendor.setIsAvailable(isAvailable);
        return mapToResponse(vendorRepository.save(vendor));
    }

    // 🔁 Mapping helper
    private VendorResponseDTO mapToResponse(Vendor vendor) {
        return VendorResponseDTO.builder()
                .vendorId(vendor.getId())   // ✅ changed from .id(...)
                .userId(vendor.getUser().getId())
                .fullName(vendor.getUser().getFullName())
                .email(vendor.getUser().getEmail().trim())
                .phone(vendor.getUser().getPhone())
                .shop_address(vendor.getShop_address())
                .area(vendor.getArea().name())
                .isActive(vendor.getUser().getIsActive())
                .serviceType(vendor.getServiceType())
                .isAvailable(vendor.getIsAvailable())
                .ratingAvg(vendor.getRatingAvg())
                .ratingCount(vendor.getRatingCount())
                .service_price(vendor.getService_price())
                .build();
    }
    
    
    @Override
    @Transactional(readOnly = true)
    public List<VendorResponseDTO> getVendorsByServiceType(ServiceType serviceType) {

        // recommended: only ACTIVE + AVAILABLE vendors
        return vendorRepository
                .findByServiceTypeAndIsAvailableTrueAndUser_IsActiveTrue(serviceType)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    
    @Override
    public VendorResponseDTO login(String email, String password) {

        User user = userRepository.findByEmail(email.trim())
                .orElseThrow(() ->
                        new RuntimeException("Invalid credentials")
                );

        // ❗ Plain password comparison (same as Customer)
        if (!user.getPasswordHash().equals(password)) {
            throw new RuntimeException("Invalid credentials");
        }

        Vendor vendor = user.getVendor();

        if (vendor == null) {
            throw new RuntimeException("Vendor not found");
        }

        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name()
        );
        
        return VendorResponseDTO.builder()
                .vendorId(vendor.getId())   // ✅ changed from .id(...)
                .userId(vendor.getUser().getId())
                .fullName(vendor.getUser().getFullName())
                .email(vendor.getUser().getEmail().trim())
                .phone(vendor.getUser().getPhone())
                .shop_address(vendor.getShop_address())
                .area(vendor.getArea().name())
                .isActive(vendor.getUser().getIsActive())
                .serviceType(vendor.getServiceType())
                .isAvailable(vendor.getIsAvailable())
                .ratingAvg(vendor.getRatingAvg())
                .ratingCount(vendor.getRatingCount())
                .service_price(vendor.getService_price())
                .token(token)
                .role(user.getRole().name())
                .build();
    }

    @Override
    public VendorResponseDTO updateVendor(Long vendorId, VendorCreateRequestDTO dto) {

        Vendor vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        User user = vendor.getUser();

        // UPDATE USER FIELDS
        user.setFullName(dto.getFullName());
        user.setPhone(dto.getPhone());
        user.setAddress(dto.getShop_address());
        user.setArea(Area.valueOf(dto.getArea().toUpperCase()));

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            user.setPasswordHash(
                    passwordEncoder.encode(dto.getPassword().trim())
            );
        }

        // UPDATE VENDOR FIELDS
        vendor.setServiceType(dto.getServiceType());
        vendor.setArea(Area.valueOf(dto.getArea().toUpperCase()));
        vendor.setShop_address(dto.getShop_address());
        vendor.setService_price(dto.getService_price());

        Vendor updatedVendor = vendorRepository.save(vendor);

        return mapToResponse(updatedVendor);
    }
    
 // ADD THIS METHOD INSIDE VendorServiceImpl (FINAL)

    @Override
    public void deleteVendor(Long vendorId) {

        Vendor vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        User user = vendor.getUser();

        // 🔥 delete USER (will cascade delete VENDOR)
        userRepository.delete(user);
    }


}
