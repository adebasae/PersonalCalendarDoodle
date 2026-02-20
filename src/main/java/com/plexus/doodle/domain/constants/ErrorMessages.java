package com.plexus.doodle.domain.constants;

public final class ErrorMessages {

	private ErrorMessages() {
		// Utility class, no instantiation allowed
	}

	// Static messages without parameter
	public static final String USER_NAME_REQUIRED = "Username is required";
	public static final String USER_EMAIL_REQUIRED = "Email is required";
	public static final String SLOT_REQUIRED = "Slot is required";
	public static final String VALIDATE_TIME_RANGE = "The end time must be later than the start time.";
	public static final String THE_USER_IS_REQUIRED = "The user is required";
	public static final String TIMES_NO_NULL = "startTime and endTime are required ";
	public static final String THE_EMAIL_IS_REGISTERED_TO_ANOTHER_USER = "The email is registered to another user";
	public static final String INVALID_DATA_MEETING = "Invalid meeting details";

	// Static messages with parameter
	public static String userNotFoundById(Long id) {
		return String.format("User id not found: %d", id);
	}

	public static String userNotFoundByEmail(String email) {
		return String.format("User email not found: %s", email);
	}

	public static String slotNotFoundById(Long id) {
		return String.format("Slot not found: %d", id);
	}

	public static String meetingNotFoundById(Long id) {
		return String.format("Meeting not found: %d", id);
	}
}
