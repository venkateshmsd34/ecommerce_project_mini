package com.example.userservice.service;

import java.util.List;
import com.example.userservice.dto.UserRequestDTO;
import com.example.userservice.dto.UserResponseDTO;

public interface UserService {
	UserResponseDTO createUser(UserRequestDTO requestDTO);

	UserResponseDTO getUserById(Long id);

	List<UserResponseDTO> getAllUsers();

	UserResponseDTO updateUser(Long id, UserRequestDTO requestDTO);

	void deleteUser(Long id);
}
