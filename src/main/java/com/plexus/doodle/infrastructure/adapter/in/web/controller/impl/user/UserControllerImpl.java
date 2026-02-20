package com.plexus.doodle.infrastructure.adapter.in.web.controller.impl.user;

import com.plexus.doodle.domain.model.User;
import com.plexus.doodle.domain.ports.in.user.CreateUserUseCase;
import com.plexus.doodle.domain.ports.in.user.GetAllUsersUseCase;
import com.plexus.doodle.domain.ports.in.user.GetUserUseCase;
import com.plexus.doodle.infrastructure.adapter.in.web.controller.interfaces.user.UserController;
import com.plexus.doodle.infrastructure.dto.UserDTO;
import com.plexus.doodle.infrastructure.dto.UserDTOMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class UserControllerImpl implements UserController {
	private final CreateUserUseCase createUserUseCase;
	private final GetUserUseCase getUserUseCase;
	private final GetAllUsersUseCase getAllUsersUseCase;
	private final UserDTOMapper mapper;
	@Override
	public ResponseEntity<UserDTO> createUser(@Valid UserDTO userDTO) {
		final User user = this.mapper.toDomain(userDTO);
		final User createdUser = this.createUserUseCase.createUser(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(this.mapper.toDTO(createdUser));
	}
	@Override
	public ResponseEntity<UserDTO> getUser(Long id) {
		final User user = this.getUserUseCase.getUser(id);
		return ResponseEntity.ok(this.mapper.toDTO(user));
	}
	@Override
	public ResponseEntity<List<UserDTO>> getAllUsers() {
		final List<User> users = this.getAllUsersUseCase.getAllUsers();
		final List<UserDTO> userDTOS = users.stream().map(this.mapper::toDTO).collect(Collectors.toList());
		return ResponseEntity.ok(userDTOS);
	}
}
