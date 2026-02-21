package com.plexus.doodle.application.service.slot;

import com.plexus.doodle.domain.exception.ReunionNotFoundException;
import com.plexus.doodle.domain.exception.SlotNotFoundException;
import com.plexus.doodle.domain.model.Meeting;
import com.plexus.doodle.domain.model.Slot;
import com.plexus.doodle.domain.ports.in.slot.AssignMeetingUseCase;
import com.plexus.doodle.domain.ports.out.event.EventPublisherPort;
import com.plexus.doodle.domain.ports.out.meeting.MeetingPort;
import com.plexus.doodle.domain.ports.out.slot.SlotPort;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AssignMeetingUseCaseImpl implements AssignMeetingUseCase {

	private final MeetingPort meetingPort;
	private final SlotPort slotPort;
	private final EventPublisherPort eventPublisherPort;

	@Override
	public Meeting assignMeetingToSlot(Long meetingId, Long slotId) {
		final Meeting meeting = this.meetingPort.findById(meetingId)
				.orElseThrow(() -> new ReunionNotFoundException(meetingId));

		final Slot slot = this.slotPort.findById(slotId).orElseThrow(() -> new SlotNotFoundException(slotId));
		slot.validateFreeSlot();
		slot.assignMeeting(meetingId);

		this.slotPort.save(slot);

		meeting.addSlotId(slotId);
		return meeting;
	}
}
