package com.plexus.doodle.application.service.meeting;

import com.plexus.doodle.domain.exception.ReunionNotFoundException;
import com.plexus.doodle.domain.model.Slot;
import com.plexus.doodle.domain.ports.out.meeting.MeetingPort;
import com.plexus.doodle.domain.ports.out.slot.SlotPort;
import com.plexus.doodle.utilTest.UtilTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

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

	@Mock
	private SlotPort slotPort;

	@InjectMocks
	private DeleteMeetingUseCaseImpl deleteMeetingUseCase;

	private Slot deletedSlot;

	@BeforeEach
	void setUp() {
		this.deletedSlot = UtilTest.buildDefaultSlot();
	}

	@Nested
	@DisplayName("Successful Deletion Tests")
	class SuccessfulDeletionTests {

		@Test
		@DisplayName("Should delete meeting when meeting exists")
		void shouldDeleteMeetingWhenMeetingExists() {
			when(DeleteMeetingUseCaseImplTest.this.meetingPort.existsById(ID_EXIST_DEFAULT)).thenReturn(true);
			when(DeleteMeetingUseCaseImplTest.this.slotPort.findByMeetingId(ID_EXIST_DEFAULT))
					.thenReturn(List.of(deletedSlot));
			doNothing().when(DeleteMeetingUseCaseImplTest.this.meetingPort).deleteById(ID_EXIST_DEFAULT);

			assertDoesNotThrow(
					() -> DeleteMeetingUseCaseImplTest.this.deleteMeetingUseCase.deleteMeeting(ID_EXIST_DEFAULT));

			verify(DeleteMeetingUseCaseImplTest.this.meetingPort).existsById(ID_EXIST_DEFAULT);
			verify(DeleteMeetingUseCaseImplTest.this.meetingPort).deleteById(ID_EXIST_DEFAULT);
			verify(DeleteMeetingUseCaseImplTest.this.slotPort).save(deletedSlot);
		}
	}

	@Nested
	@DisplayName("Meeting Not Found Tests")
	class MeetingNotFoundTests {

		@Test
		@DisplayName("Should throw ReunionNotFoundException when meeting does not exist")
		void shouldThrowExceptionWhenMeetingDoesNotExist() {
			when(DeleteMeetingUseCaseImplTest.this.meetingPort.existsById(ID_NOT_FOUND)).thenReturn(false);

			assertThrows(ReunionNotFoundException.class,
					() -> DeleteMeetingUseCaseImplTest.this.deleteMeetingUseCase.deleteMeeting(ID_NOT_FOUND));
			verify(DeleteMeetingUseCaseImplTest.this.meetingPort).existsById(ID_NOT_FOUND);
			verify(DeleteMeetingUseCaseImplTest.this.meetingPort, never()).deleteById(anyLong());
		}
	}
}
