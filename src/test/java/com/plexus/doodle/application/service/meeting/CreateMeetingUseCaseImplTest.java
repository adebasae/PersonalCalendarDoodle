package com.plexus.doodle.application.service.meeting;

import com.plexus.doodle.domain.exception.InvalidMeetingException;
import com.plexus.doodle.domain.model.Meeting;
import com.plexus.doodle.domain.ports.out.meeting.MeetingPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static com.plexus.doodle.utilTest.UtilTest.buildDefaultMeeting;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CreateMeetingUseCase Tests")
class CreateMeetingUseCaseImplTest {

	@Mock
	private MeetingPort meetingPort;

	@InjectMocks
	private CreateMeetingUseCaseImpl createMeetingUseCase;

	private Meeting validMeeting;

	@BeforeEach
	void setUp() {
		validMeeting = buildDefaultMeeting();
	}

	@Nested
	@DisplayName("Successful Creation Tests")
	class SuccessfulCreationTests {

		@Test
		@DisplayName("Should create meeting when all data is valid")
		void shouldCreateMeetingWhenDataIsValid() {
			when(meetingPort.findByTitle(validMeeting.getTitle())).thenReturn(Optional.empty());
			when(meetingPort.save(any(Meeting.class))).thenAnswer(invocation -> {
				Meeting savedMeeting = invocation.getArgument(0);
				savedMeeting.setId(1L);
				return savedMeeting;
			});

			Meeting result = createMeetingUseCase.createMeeting(validMeeting);

			assertNotNull(result);
			assertNotNull(result.getCreatedAt());
			verify(meetingPort).findByTitle(validMeeting.getTitle());
			verify(meetingPort).save(any(Meeting.class));
		}
	}

	@Nested
	@DisplayName("Validation Failure Tests")
	class ValidationFailureTests {

		@Test
		@DisplayName("Should throw InvalidMeetingException when title is null")
		void shouldThrowExceptionWhenTitleIsNull() {
			validMeeting.setTitle(null);

			assertThrows(InvalidMeetingException.class, () -> createMeetingUseCase.createMeeting(validMeeting));
			verify(meetingPort, never()).save(any());
		}

		@Test
		@DisplayName("Should throw InvalidMeetingException when title is blank")
		void shouldThrowExceptionWhenTitleIsBlank() {
			validMeeting.setTitle("   ");

			assertThrows(InvalidMeetingException.class, () -> createMeetingUseCase.createMeeting(validMeeting));
			verify(meetingPort, never()).save(any());
		}

		@Test
		@DisplayName("Should throw InvalidMeetingException when user count is null")
		void shouldThrowExceptionWhenUserCountIsNull() {
			validMeeting.setUserCount(null);

			assertThrows(InvalidMeetingException.class, () -> createMeetingUseCase.createMeeting(validMeeting));
			verify(meetingPort, never()).save(any());
		}

		@Test
		@DisplayName("Should throw InvalidMeetingException when user count is zero")
		void shouldThrowExceptionWhenUserCountIsZero() {
			validMeeting.setUserCount(0);

			assertThrows(InvalidMeetingException.class, () -> createMeetingUseCase.createMeeting(validMeeting));
			verify(meetingPort, never()).save(any());
		}
	}

	@Nested
	@DisplayName("Duplicate Title Tests")
	class DuplicateTitleTests {

		@Test
		@DisplayName("Should throw InvalidMeetingException when title already exists")
		void shouldThrowExceptionWhenTitleAlreadyExists() {
			Meeting existingMeeting = buildDefaultMeeting();
			existingMeeting.setId(2L);
			existingMeeting.setTitle("Test Meeting");

			when(meetingPort.findByTitle(validMeeting.getTitle())).thenReturn(Optional.of(existingMeeting));

			assertThrows(InvalidMeetingException.class, () -> createMeetingUseCase.createMeeting(validMeeting));
			verify(meetingPort, never()).save(any());
		}
	}
}
