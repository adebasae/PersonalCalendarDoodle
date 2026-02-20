package com.plexus.doodle.application.service.meeting;

import com.plexus.doodle.domain.exception.ReunionNotFoundException;
import com.plexus.doodle.domain.model.Meeting;
import com.plexus.doodle.domain.ports.in.meeting.GetMeetingUseCase;
import com.plexus.doodle.domain.ports.out.meeting.MeetingPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GetMeetingUseCaseImpl implements GetMeetingUseCase {
	private final MeetingPort meetingPort;
	@Override
	@Transactional(readOnly = true)
	public Meeting getMeeting(Long meetingId) {
		return this.meetingPort.findById(meetingId).orElseThrow(() -> new ReunionNotFoundException(meetingId));
	}
}
