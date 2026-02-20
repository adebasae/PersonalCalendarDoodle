package com.plexus.doodle.domain.ports.in.user;

import com.plexus.doodle.domain.model.User;

import java.util.List;

public interface GetAllUsersUseCase {
	List<User> getAllUsers();
}
