package com.plexus.doodle.application.service.mapper;

import com.plexus.doodle.domain.event.AssignMeetingToSlotEvent;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.time.LocalDateTime;
import java.util.UUID;

@Mapper(componentModel = "spring")
public interface AssignMeetingToSlotEventMapper {

	@Mapping(target = "eventId", ignore = true)
	@Mapping(target = "createdAt", ignore = true)
	AssignMeetingToSlotEvent mapToEventDomainAssignMeeting(Long meetingId, Long slotId);

	@AfterMapping
	default void mapToEventDomainAssignMeetingAfter(@MappingTarget AssignMeetingToSlotEvent event) {
		event.setEventId(UUID.randomUUID().toString());
		event.setCreatedAt(LocalDateTime.now());
	}
}
