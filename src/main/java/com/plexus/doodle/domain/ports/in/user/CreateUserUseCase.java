package com.plexus.doodle.domain.ports.in.user;

import com.plexus.doodle.domain.model.User;

public interface CreateUserUseCase {
	User createUser(User user);
}
