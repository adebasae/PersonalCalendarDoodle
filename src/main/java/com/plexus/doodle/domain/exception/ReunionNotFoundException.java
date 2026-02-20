package com.plexus.doodle.domain.exception;

import com.plexus.doodle.domain.constants.ErrorMessages;

public class ReunionNotFoundException extends RuntimeException {
	public ReunionNotFoundException(Long id) {
		super(ErrorMessages.meetingNotFoundById(id));
	}
}
