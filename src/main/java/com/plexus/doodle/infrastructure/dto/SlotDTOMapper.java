package com.plexus.doodle.infrastructure.dto;

import com.plexus.doodle.domain.model.Slot;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SlotDTOMapper {
    SlotDTO toDTO(Slot domain);
    Slot toDomain(SlotDTO dto);
}

