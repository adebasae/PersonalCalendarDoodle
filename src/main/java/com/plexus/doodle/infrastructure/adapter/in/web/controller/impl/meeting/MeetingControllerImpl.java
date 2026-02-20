package com.plexus.doodle.infrastructure.adapter.in.web.controller.impl.meeting;

import com.plexus.doodle.domain.model.Meeting;
import com.plexus.doodle.domain.ports.in.meeting.CreateMeetingUseCase;
import com.plexus.doodle.domain.ports.in.meeting.DeleteMeetingUseCase;
import com.plexus.doodle.domain.ports.in.meeting.GetMeetingUseCase;
import com.plexus.doodle.domain.ports.in.meeting.UpdateMeetingUseCase;
import com.plexus.doodle.infrastructure.adapter.in.web.controller.interfaces.meeting.MeetingController;
import com.plexus.doodle.infrastructure.dto.MeetingDTO;
import com.plexus.doodle.infrastructure.dto.MeetingDTOMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class MeetingControllerImpl implements MeetingController {
	private final CreateMeetingUseCase createMeetingUseCase;
	private final GetMeetingUseCase getMeetingUseCase;
	private final UpdateMeetingUseCase updateMeetingUseCase;
	private final DeleteMeetingUseCase deleteMeetingUseCase;
	private final MeetingDTOMapper mapper;
	@Override
	public ResponseEntity<MeetingDTO> createMeeting(@Valid MeetingDTO meetingDTO) {
		final Meeting meeting = this.mapper.toDomain(meetingDTO);
		final Meeting createdMeeting = this.createMeetingUseCase.createMeeting(meeting);
		return ResponseEntity.status(HttpStatus.CREATED).body(this.mapper.toDTO(createdMeeting));
	}
	@Override
	public ResponseEntity<MeetingDTO> getMeeting(Long id) {
		final Meeting meeting = this.getMeetingUseCase.getMeeting(id);
		return ResponseEntity.ok(this.mapper.toDTO(meeting));
	}
	@Override
	public ResponseEntity<MeetingDTO> updateMeeting(Long id, MeetingDTO meetingDTO) {
		final Meeting meeting = this.mapper.toDomain(meetingDTO);
		final Meeting updatedMeeting = this.updateMeetingUseCase.updateMeeting(id, meeting);
		return ResponseEntity.ok(this.mapper.toDTO(updatedMeeting));
	}
	@Override
	public ResponseEntity<Void> deleteMeeting(Long id) {
		this.deleteMeetingUseCase.deleteMeeting(id);
		return ResponseEntity.noContent().build();
	}
	@Override
	public ResponseEntity<MeetingDTO> assignMeetingToSlot(Long slotId, Long meetingId) {
		return null;
	}
}
