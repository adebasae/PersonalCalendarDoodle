package com.plexus.doodle.domain.ports.in.slot;

import com.plexus.doodle.domain.model.Meeting;

public interface AssignMeetingUseCase {
	Meeting assignMeetingToSlot(Long meetingId, Long slotId);
}
