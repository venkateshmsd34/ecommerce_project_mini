package com.example.userservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.userservice.dto.UserRequestDTO;
import com.example.userservice.dto.UserResponseDTO;
import com.example.userservice.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@PostMapping
	public UserResponseDTO createUser(@RequestBody UserRequestDTO requestDTO) {
		return userService.createUser(requestDTO);
	}

	@GetMapping("/{id}")
	public UserResponseDTO getUserById(@PathVariable Long id) {
		return userService.getUserById(id);
	}

	@GetMapping
	public List<UserResponseDTO> getAllUsers() {
		return userService.getAllUsers();
	}

	@PutMapping("/{id}")
	public UserResponseDTO updateUser(@PathVariable Long id, @RequestBody UserRequestDTO requestDTO) {
		return userService.updateUser(id, requestDTO);
	}

	@DeleteMapping("/{id}")
	public String deleteUser(@PathVariable Long id) {
		userService.deleteUser(id);
		return "User with id " + id + " deleted successfully!";
	}
}
