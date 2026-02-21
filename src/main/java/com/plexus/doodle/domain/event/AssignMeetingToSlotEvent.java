package com.plexus.doodle.domain.event;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AssignMeetingToSlotEvent {

	private String eventId;
	private Long meetingId;
	private Long slotId;
	private LocalDateTime createdAt;
}
