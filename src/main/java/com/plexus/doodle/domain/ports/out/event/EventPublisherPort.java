package com.plexus.doodle.domain.ports.out.event;

import com.plexus.doodle.domain.event.AssignMeetingToSlotEvent;

public interface EventPublisherPort {
	void publishAssignMeetingToSlotEvent(AssignMeetingToSlotEvent event);
}
