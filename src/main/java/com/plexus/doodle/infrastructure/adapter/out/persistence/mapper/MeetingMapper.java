package com.plexus.doodle.infrastructure.adapter.out.persistence.mapper;

import com.plexus.doodle.domain.model.Meeting;
import com.plexus.doodle.infrastructure.adapter.out.persistence.entity.MeetingEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface MeetingMapper {
	@Mapping(source = "slots", target = "slotIds", qualifiedByName = "slotsToIds")
	Meeting toDomain(MeetingEntity entity);
	@Mapping(target = "slots", ignore = true)
	MeetingEntity toEntity(Meeting domain);
	@org.mapstruct.Named("slotsToIds")
	default java.util.List<Long> slotsToIds(
			List<com.plexus.doodle.infrastructure.adapter.out.persistence.entity.SlotEntity> slots) {
		if (slots == null) {
			return null;
		}
		return slots.stream().map(com.plexus.doodle.infrastructure.adapter.out.persistence.entity.SlotEntity::getId)
				.collect(Collectors.toList());
	}
}
