package com.plexus.doodle.domain.ports.in.meeting;

import com.plexus.doodle.domain.model.Meeting;

public interface UpdateMeetingUseCase {
	Meeting updateMeeting(Long meetingId, Meeting meeting);
}
