package com.plexus.doodle.application.service.meeting;

import com.plexus.doodle.application.service.mapper.AssignMeetingToSlotEventMapper;
import com.plexus.doodle.domain.event.AssignMeetingToSlotEvent;
import com.plexus.doodle.domain.exception.ReunionNotFoundException;
import com.plexus.doodle.domain.exception.SlotNotFoundException;
import com.plexus.doodle.domain.model.Slot;
import com.plexus.doodle.domain.ports.in.meeting.AssignMeetingToSlotUseCase;
import com.plexus.doodle.domain.ports.out.event.EventPublisherPort;
import com.plexus.doodle.domain.ports.out.meeting.MeetingPort;
import com.plexus.doodle.domain.ports.out.slot.SlotPort;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class AssignMeetingToSlotUseCaseImpl implements AssignMeetingToSlotUseCase {

	private final MeetingPort meetingPort;
	private final SlotPort slotPort;
	private final EventPublisherPort eventPublisherPort;
	private final AssignMeetingToSlotEventMapper assignMeetingToSlotEventMapper;

	@Override
	public void assignMeetingToSlot(Long meetingId, Long slotId) {

		this.meetingPort.findById(meetingId).orElseThrow(() -> new ReunionNotFoundException(meetingId));

		final Slot slot = this.slotPort.findById(slotId).orElseThrow(() -> new SlotNotFoundException(slotId));
		slot.validateFreeSlot();

		final AssignMeetingToSlotEvent event = this.assignMeetingToSlotEventMapper
				.mapToEventDomainAssignMeeting(meetingId, slotId);

		log.info("Publishing AssignMeetingToSlotEvent: meetingId={}, slotId={}", meetingId, slotId);

		this.eventPublisherPort.publishAssignMeetingToSlotEvent(event);
	}
}
