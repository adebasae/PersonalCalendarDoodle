package com.plexus.doodle.infrastructure.dto;

import com.plexus.doodle.domain.model.User;
import com.plexus.doodle.domain.model.vo.EmailVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserDTOMapper {
	@Mapping(source = "emailVO", target = "email")
	UserDTO toDTO(User domain);
	@Mapping(source = "email", target = "emailVO")
	User toDomain(UserDTO dto);
	default String mapEmailVOToString(EmailVO emailVO) {
		return emailVO != null ? emailVO.value() : null;
	}
	default EmailVO mapStringToEmailVO(String email) {
		return email != null ? new EmailVO(email) : null;
	}
}
