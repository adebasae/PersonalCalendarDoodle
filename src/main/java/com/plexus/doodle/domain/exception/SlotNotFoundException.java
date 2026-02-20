package com.plexus.doodle.domain.exception;

public class SlotNotFoundException extends RuntimeException {
	public SlotNotFoundException(Long id) {
		super(com.plexus.doodle.domain.constants.ErrorMessages.slotNotFoundById(id));
	}
}
