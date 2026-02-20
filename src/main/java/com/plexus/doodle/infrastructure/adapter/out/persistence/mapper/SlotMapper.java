package com.plexus.doodle.infrastructure.adapter.out.persistence.mapper;

import com.plexus.doodle.domain.model.Slot;
import com.plexus.doodle.domain.model.vo.TimeRange;
import com.plexus.doodle.infrastructure.adapter.out.persistence.entity.MeetingEntity;
import com.plexus.doodle.infrastructure.adapter.out.persistence.entity.SlotEntity;
import com.plexus.doodle.infrastructure.adapter.out.persistence.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.time.LocalDateTime;

@Mapper(componentModel = "spring")
public interface SlotMapper {

	@Mapping(source = "user.id", target = "userId")
	@Mapping(source = "meeting.id", target = "eventId")
	@Mapping(target = "timeRangeVo", expression = "java(mapTimesToTimeRange(entity.getStartTime(), entity.getEndTime()))")
	Slot toDomain(SlotEntity entity);

	@Mapping(source = "userParam", target = "user")
	@Mapping(source = "meetingParam", target = "meeting")
	@Mapping(source = "domain.id", target = "id")
	@Mapping(source = "domain.timeRangeVo.startTime", target = "startTime")
	@Mapping(source = "domain.timeRangeVo.endTime", target = "endTime")
	@Mapping(source = "domain.status", target = "status")
	@Mapping(source = "domain.createdAt", target = "createdAt")
	@Mapping(source = "domain.updatedAt", target = "updatedAt")
	SlotEntity toEntity(Slot domain, UserEntity userParam, MeetingEntity meetingParam);

	@Named("mapTimesToTimeRange")
	default TimeRange mapTimesToTimeRange(LocalDateTime startTime, LocalDateTime endTime) {
		if (startTime == null || endTime == null)
			return null;
		return new TimeRange(startTime, endTime);
	}
}
