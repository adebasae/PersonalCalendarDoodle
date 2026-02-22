package com.plexus.doodle.application.service.meeting;

import com.plexus.doodle.domain.exception.ReunionNotFoundException;
import com.plexus.doodle.domain.model.Slot;
import com.plexus.doodle.domain.ports.in.meeting.DeleteMeetingUseCase;
import com.plexus.doodle.domain.ports.out.meeting.MeetingPort;
import com.plexus.doodle.domain.ports.out.slot.SlotPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DeleteMeetingUseCaseImpl implements DeleteMeetingUseCase {
	private final MeetingPort meetingPort;
	private final SlotPort slotPort;

	@Override
	@Transactional
	public void deleteMeeting(Long meetingId) {
		if (!this.meetingPort.existsById(meetingId)) {
			throw new ReunionNotFoundException(meetingId);
		}
		final List<Slot> slotToRemove = this.slotPort.findByMeetingId(meetingId);
		slotToRemove.forEach(slot -> {
			slot.markAsFree();
			this.slotPort.save(slot);
		});

		this.meetingPort.deleteById(meetingId);
	}
}
