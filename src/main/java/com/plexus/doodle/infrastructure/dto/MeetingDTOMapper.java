package com.plexus.doodle.infrastructure.dto;

import com.plexus.doodle.domain.model.Meeting;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MeetingDTOMapper {
	MeetingDTO toDTO(Meeting domain);
	Meeting toDomain(MeetingDTO dto);
}
