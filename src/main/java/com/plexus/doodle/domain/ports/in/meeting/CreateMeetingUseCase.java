package com.plexus.doodle.domain.ports.in.meeting;

import com.plexus.doodle.domain.model.Meeting;

public interface CreateMeetingUseCase {
	Meeting createMeeting(Meeting meeting);
}
