package com.plexus.doodle.application.service.meeting;

import com.plexus.doodle.domain.exception.ReunionNotFoundException;
import com.plexus.doodle.domain.ports.out.meeting.MeetingPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static com.plexus.doodle.utilTest.UtilTest.ID_EXIST_DEFAULT;
import static com.plexus.doodle.utilTest.UtilTest.ID_NOT_FOUND;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("DeleteMeetingUseCase Tests")
class DeleteMeetingUseCaseImplTest {

	@Mock
	private MeetingPort meetingPort;

	@InjectMocks
	private DeleteMeetingUseCaseImpl deleteMeetingUseCase;

	@Nested
	@DisplayName("Successful Deletion Tests")
	class SuccessfulDeletionTests {

		@Test
		@DisplayName("Should delete meeting when meeting exists")
		void shouldDeleteMeetingWhenMeetingExists() {
			when(meetingPort.existsById(ID_EXIST_DEFAULT)).thenReturn(true);
			doNothing().when(meetingPort).deleteById(ID_EXIST_DEFAULT);

			assertDoesNotThrow(() -> deleteMeetingUseCase.deleteMeeting(ID_EXIST_DEFAULT));
			verify(meetingPort).existsById(ID_EXIST_DEFAULT);
			verify(meetingPort).deleteById(ID_EXIST_DEFAULT);
		}
	}

	@Nested
	@DisplayName("Meeting Not Found Tests")
	class MeetingNotFoundTests {

		@Test
		@DisplayName("Should throw ReunionNotFoundException when meeting does not exist")
		void shouldThrowExceptionWhenMeetingDoesNotExist() {
			when(meetingPort.existsById(ID_NOT_FOUND)).thenReturn(false);

			assertThrows(ReunionNotFoundException.class, () -> deleteMeetingUseCase.deleteMeeting(ID_NOT_FOUND));
			verify(meetingPort).existsById(ID_NOT_FOUND);
			verify(meetingPort, never()).deleteById(anyLong());
		}
	}
}
