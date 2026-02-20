package com.plexus.doodle.application.service.meeting;

import com.plexus.doodle.domain.exception.InvalidMeetingException;
import com.plexus.doodle.domain.model.Meeting;
import com.plexus.doodle.domain.ports.in.meeting.CreateMeetingUseCase;
import com.plexus.doodle.domain.ports.out.meeting.MeetingPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import lombok.RequiredArgsConstructor;
import static com.plexus.doodle.domain.constants.ErrorMessages.THE_EMAIL_IS_REGISTERED_TO_ANOTHER_USER;

@Service
@RequiredArgsConstructor
public class CreateMeetingUseCaseImpl implements CreateMeetingUseCase {
	private final MeetingPort meetingPort;
	@Override
	@Transactional
	public Meeting createMeeting(Meeting meeting) {
		meeting.validateMeeting();
		this.validateTitle(meeting.getTitle());
		meeting.setCreatedAt(LocalDateTime.now());
		return this.meetingPort.save(meeting);
	}
	private void validateTitle(String title) {
		this.meetingPort.findByTitle(title).ifPresent(existingUser -> {
			throw new InvalidMeetingException(THE_EMAIL_IS_REGISTERED_TO_ANOTHER_USER);
		});
	}
}
