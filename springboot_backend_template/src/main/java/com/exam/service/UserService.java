package com.exam.service;

import com.exam.Enum.Role;
import com.exam.dtos.UserRequestDTO;
import com.exam.dtos.UserResponseDTO;

import java.util.List;

public interface UserService {

    UserResponseDTO createUser(UserRequestDTO userRequestDTO);

    UserResponseDTO getUserById(Long id);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO updateUser(Long id, UserRequestDTO userRequestDTO);

    void deactivateUser(Long id);
    
    void deleteUserByUserId(Long userId, Role serviceType);
}
