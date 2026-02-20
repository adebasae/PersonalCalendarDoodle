package com.plexus.doodle.application.service.meeting;

import com.plexus.doodle.domain.exception.ReunionNotFoundException;
import com.plexus.doodle.domain.ports.in.meeting.DeleteMeetingUseCase;
import com.plexus.doodle.domain.ports.out.meeting.MeetingPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DeleteMeetingUseCaseImpl implements DeleteMeetingUseCase {
	private final MeetingPort meetingPort;
	@Override
	@Transactional
	public void deleteMeeting(Long meetingId) {
		if (!this.meetingPort.existsById(meetingId)) {
			throw new ReunionNotFoundException(meetingId);
		}
		this.meetingPort.deleteById(meetingId);
	}
}
