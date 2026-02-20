package com.plexus.doodle.infrastructure.adapter.in.web.controller.interfaces.user;

import com.plexus.doodle.infrastructure.dto.UserDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Users", description = "API for user management")
@RequestMapping("/api/users")
public interface UserController {
	@Operation(summary = "Create a new user")
	@ApiResponses(value = {@ApiResponse(responseCode = "201", description = "User created successfully"),
			@ApiResponse(responseCode = "400", description = "Invalid data")})
	@PostMapping
	ResponseEntity<UserDTO> createUser(@Valid @RequestBody UserDTO userDTO);
	@Operation(summary = "Get user by ID")
	@ApiResponses(value = {@ApiResponse(responseCode = "200", description = "User found"),
			@ApiResponse(responseCode = "404", description = "User not found")})
	@GetMapping("/{id}")
	ResponseEntity<UserDTO> getUser(@PathVariable Long id);
	@Operation(summary = "Get all users")
	@ApiResponse(responseCode = "200", description = "User list retrieved successfully")
	@GetMapping
	ResponseEntity<List<UserDTO>> getAllUsers();
}
