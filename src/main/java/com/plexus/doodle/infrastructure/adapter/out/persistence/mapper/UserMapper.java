package com.plexus.doodle.infrastructure.adapter.out.persistence.mapper;

import com.plexus.doodle.domain.model.User;
import com.plexus.doodle.domain.model.vo.EmailVO;
import com.plexus.doodle.infrastructure.adapter.out.persistence.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
	@Mapping(target = "slots", ignore = true)
	@Mapping(source = "email", target = "emailVO", qualifiedByName = "mapStringToEmailVO")
	User toDomain(UserEntity entity);
	@Mapping(target = "slots", ignore = true)
	@Mapping(source = "emailVO", target = "email", qualifiedByName = "mapEmailVOToString")
	UserEntity toEntity(User domain);
	@org.mapstruct.Named("mapEmailVOToString")
	default String mapEmailVOToString(EmailVO emailVO) {
		return emailVO != null ? emailVO.value() : null;
	}
	@org.mapstruct.Named("mapStringToEmailVO")
	default EmailVO mapStringToEmailVO(String email) {
		return email != null ? new EmailVO(email) : null;
	}
}
