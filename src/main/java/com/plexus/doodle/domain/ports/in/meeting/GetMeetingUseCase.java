package com.plexus.doodle.domain.ports.in.meeting;

import com.plexus.doodle.domain.model.Meeting;

public interface GetMeetingUseCase {
	Meeting getMeeting(Long meetingId);
}
