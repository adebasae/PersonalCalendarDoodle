package com.plexus.doodle.application.service.slot;

import com.plexus.doodle.domain.exception.InvalidSlotException;
import com.plexus.doodle.domain.exception.ReunionNotFoundException;
import com.plexus.doodle.domain.exception.SlotNotFoundException;
import com.plexus.doodle.domain.model.Meeting;
import com.plexus.doodle.domain.model.Slot;
import com.plexus.doodle.domain.model.SlotStatus;
import com.plexus.doodle.domain.ports.out.event.EventPublisherPort;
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

import java.util.Optional;

import static com.plexus.doodle.utilTest.UtilTest.ID_EXIST_DEFAULT;
import static com.plexus.doodle.utilTest.UtilTest.ID_NOT_FOUND;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("AssignMeetingUseCase Tests")
class AssignMeetingUseCaseImplTest {

	@Mock
	private MeetingPort meetingPort;

	@Mock
	private SlotPort slotPort;

	@Mock
	private EventPublisherPort eventPublisherPort;

	@InjectMocks
	private AssignMeetingUseCaseImpl assignMeetingUseCase;

	private Meeting existingMeeting;
	private Slot freeSlot;

	@BeforeEach
	void setUp() {
		existingMeeting = UtilTest.buildDefaultMeeting();
		freeSlot = UtilTest.buildDefaultSlot();
	}

	@Nested
	@DisplayName("Successful Assignment Tests")
	class SuccessfulAssignmentTests {

		@Test
		@DisplayName("Should assign meeting to slot when both exist and slot is free")
		void shouldAssignMeetingToSlotWhenBothExistAndSlotIsFree() {
			when(meetingPort.findById(ID_EXIST_DEFAULT)).thenReturn(Optional.of(existingMeeting));
			when(slotPort.findById(ID_EXIST_DEFAULT)).thenReturn(Optional.of(freeSlot));
			when(slotPort.save(any(Slot.class))).thenAnswer(invocation -> invocation.getArgument(0));

			Meeting result = assignMeetingUseCase.assignMeetingToSlot(ID_EXIST_DEFAULT, ID_EXIST_DEFAULT);

			assertNotNull(result);
			assertTrue(result.getSlotIds().contains(ID_EXIST_DEFAULT));
			assertEquals(SlotStatus.BUSY, freeSlot.getStatus());
			assertEquals(ID_EXIST_DEFAULT, freeSlot.getEventId());
			verify(meetingPort).findById(ID_EXIST_DEFAULT);
			verify(slotPort).findById(ID_EXIST_DEFAULT);
			verify(slotPort).save(freeSlot);
		}
	}

	@Nested
	@DisplayName("Meeting Not Found Tests")
	class MeetingNotFoundTests {

		@Test
		@DisplayName("Should throw ReunionNotFoundException when meeting does not exist")
		void shouldThrowExceptionWhenMeetingDoesNotExist() {
			when(meetingPort.findById(ID_NOT_FOUND)).thenReturn(Optional.empty());

			assertThrows(ReunionNotFoundException.class,
					() -> assignMeetingUseCase.assignMeetingToSlot(ID_NOT_FOUND, ID_EXIST_DEFAULT));
			verify(slotPort, never()).save(any());
		}
	}

	@Nested
	@DisplayName("Slot Not Found Tests")
	class SlotNotFoundTests {

		@Test
		@DisplayName("Should throw SlotNotFoundException when slot does not exist")
		void shouldThrowExceptionWhenSlotDoesNotExist() {
			when(meetingPort.findById(ID_EXIST_DEFAULT)).thenReturn(Optional.of(existingMeeting));
			when(slotPort.findById(ID_NOT_FOUND)).thenReturn(Optional.empty());

			assertThrows(SlotNotFoundException.class,
					() -> assignMeetingUseCase.assignMeetingToSlot(ID_EXIST_DEFAULT, ID_NOT_FOUND));
			verify(slotPort, never()).save(any());
		}
	}

	@Nested
	@DisplayName("Slot Not Free Tests")
	class SlotNotFreeTests {

		@Test
		@DisplayName("Should throw InvalidSlotException when slot is busy")
		void shouldThrowExceptionWhenSlotIsBusy() {
			freeSlot.setStatus(SlotStatus.BUSY);

			when(meetingPort.findById(ID_EXIST_DEFAULT)).thenReturn(Optional.of(existingMeeting));
			when(slotPort.findById(ID_EXIST_DEFAULT)).thenReturn(Optional.of(freeSlot));

			assertThrows(InvalidSlotException.class,
					() -> assignMeetingUseCase.assignMeetingToSlot(ID_EXIST_DEFAULT, ID_EXIST_DEFAULT));
			verify(slotPort, never()).save(any());
		}
	}
}
