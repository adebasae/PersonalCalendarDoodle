package com.plexus.doodle.application.service.meeting;

import com.plexus.doodle.domain.exception.ReunionNotFoundException;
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

import static com.plexus.doodle.utilTest.UtilTest.TEST_MEETING;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("GetMeetingUseCase Tests")
class GetMeetingUseCaseImplTest {

	@Mock
	private MeetingPort meetingPort;

	@InjectMocks
	private GetMeetingUseCaseImpl getMeetingUseCase;

	private Meeting existingMeeting;

	@BeforeEach
	void setUp() {
		existingMeeting = new Meeting();
		existingMeeting.setId(1L);
		existingMeeting.setTitle(TEST_MEETING);
		existingMeeting.setDescription("Test Description");
		existingMeeting.setUserCount(5);
	}

	@Nested
	@DisplayName("Successful Retrieval Tests")
	class SuccessfulRetrievalTests {

		@Test
		@DisplayName("Should return meeting when meeting exists")
		void shouldReturnMeetingWhenMeetingExists() {
			when(meetingPort.findById(1L)).thenReturn(Optional.of(existingMeeting));

			Meeting result = getMeetingUseCase.getMeeting(1L);

			assertNotNull(result);
			assertEquals(1L, result.getId());
			assertEquals(TEST_MEETING, result.getTitle());
			verify(meetingPort).findById(1L);
		}
	}

	@Nested
	@DisplayName("Meeting Not Found Tests")
	class MeetingNotFoundTests {

		@Test
		@DisplayName("Should throw ReunionNotFoundException when meeting does not exist")
		void shouldThrowExceptionWhenMeetingDoesNotExist() {
			when(meetingPort.findById(999L)).thenReturn(Optional.empty());

			assertThrows(ReunionNotFoundException.class, () -> getMeetingUseCase.getMeeting(999L));
			verify(meetingPort).findById(999L);
		}
	}
}
