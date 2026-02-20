package com.plexus.doodle.domain.exception;

import com.plexus.doodle.domain.constants.ErrorMessages;

public class UserNotFoundException extends RuntimeException {
	public UserNotFoundException(Long id) {
		super(ErrorMessages.userNotFoundById(id));
	}

	public UserNotFoundException(String email) {
		super(ErrorMessages.userNotFoundByEmail(email));
	}
}
