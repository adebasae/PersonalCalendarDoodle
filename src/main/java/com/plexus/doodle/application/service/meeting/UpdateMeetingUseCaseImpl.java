package com.plexus.doodle.application.service.meeting;

import com.plexus.doodle.domain.exception.ReunionNotFoundException;
import com.plexus.doodle.domain.model.Meeting;
import com.plexus.doodle.domain.ports.in.meeting.UpdateMeetingUseCase;
import com.plexus.doodle.domain.ports.out.meeting.MeetingPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UpdateMeetingUseCaseImpl implements UpdateMeetingUseCase {
	private final MeetingPort meetingPort;
	@Override
	@Transactional
	public Meeting updateMeeting(Long meetingId, Meeting updatedMeeting) {
		final Meeting existingMeeting = this.meetingPort.findById(meetingId)
				.orElseThrow(() -> new ReunionNotFoundException(meetingId));
		if (updatedMeeting.getTitle() != null) {
			existingMeeting.setTitle(updatedMeeting.getTitle());
		}
		if (updatedMeeting.getDescription() != null) {
			existingMeeting.setDescription(updatedMeeting.getDescription());
		}
		if (updatedMeeting.getUserCount() != null) {
			existingMeeting.setUserCount(updatedMeeting.getUserCount());
		}
		return this.meetingPort.save(existingMeeting);
	}
}
