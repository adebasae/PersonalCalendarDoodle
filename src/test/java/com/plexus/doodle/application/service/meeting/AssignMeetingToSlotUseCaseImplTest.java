package com.plexus.doodle.application.service.meeting;

import com.plexus.doodle.application.service.mapper.AssignMeetingToSlotEventMapper;
import com.plexus.doodle.domain.event.AssignMeetingToSlotEvent;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("AssignMeetingToSlotUseCase Tests")
class AssignMeetingToSlotUseCaseImplTest {

	@Mock
	private MeetingPort meetingPort;

	@Mock
	private SlotPort slotPort;

	@Mock
	private EventPublisherPort eventPublisherPort;

	@Mock
	private AssignMeetingToSlotEventMapper assignMeetingToSlotEventMapper;

	@InjectMocks
	private AssignMeetingToSlotUseCaseImpl assignMeetingToSlotUseCase;

	private Meeting existingMeeting;
	private Slot freeSlot;

	@BeforeEach
	void setUp() {
		existingMeeting = UtilTest.buildDefaultMeeting();
		freeSlot = UtilTest.buildDefaultSlot();
	}

	@Test
	@DisplayName("Should publish event when meeting and slot are valid")
	void shouldPublishEventWhenMeetingAndSlotAreValid() {
		AssignMeetingToSlotEvent event = AssignMeetingToSlotEvent.builder().meetingId(1L).slotId(1L)
				.eventId("test-event-id").createdAt(LocalDateTime.now()).build();

		when(meetingPort.findById(1L)).thenReturn(Optional.of(existingMeeting));
		when(slotPort.findById(1L)).thenReturn(Optional.of(freeSlot));
		when(assignMeetingToSlotEventMapper.mapToEventDomainAssignMeeting(1L, 1L)).thenReturn(event);
		doNothing().when(eventPublisherPort).publishAssignMeetingToSlotEvent(any());

		assertDoesNotThrow(() -> assignMeetingToSlotUseCase.assignMeetingToSlot(1L, 1L));

		verify(meetingPort).findById(1L);
		verify(slotPort).findById(1L);
		verify(eventPublisherPort).publishAssignMeetingToSlotEvent(event);
	}

	@Test
	@DisplayName("Should throw ReunionNotFoundException when meeting does not exist")
	void shouldThrowExceptionWhenMeetingDoesNotExist() {
		when(meetingPort.findById(999L)).thenReturn(Optional.empty());

		assertThrows(ReunionNotFoundException.class, () -> assignMeetingToSlotUseCase.assignMeetingToSlot(999L, 1L));
		verify(eventPublisherPort, never()).publishAssignMeetingToSlotEvent(any());
	}

	@Test
	@DisplayName("Should throw SlotNotFoundException when slot does not exist")
	void shouldThrowExceptionWhenSlotDoesNotExist() {
		when(meetingPort.findById(1L)).thenReturn(Optional.of(existingMeeting));
		when(slotPort.findById(999L)).thenReturn(Optional.empty());

		assertThrows(SlotNotFoundException.class, () -> assignMeetingToSlotUseCase.assignMeetingToSlot(1L, 999L));
		verify(eventPublisherPort, never()).publishAssignMeetingToSlotEvent(any());
	}

	@Test
	@DisplayName("Should throw InvalidSlotException when slot is busy")
	void shouldThrowExceptionWhenSlotIsBusy() {
		freeSlot.setStatus(SlotStatus.BUSY);

		when(meetingPort.findById(1L)).thenReturn(Optional.of(existingMeeting));
		when(slotPort.findById(1L)).thenReturn(Optional.of(freeSlot));

		assertThrows(InvalidSlotException.class, () -> assignMeetingToSlotUseCase.assignMeetingToSlot(1L, 1L));
		verify(eventPublisherPort, never()).publishAssignMeetingToSlotEvent(any());
	}
}
