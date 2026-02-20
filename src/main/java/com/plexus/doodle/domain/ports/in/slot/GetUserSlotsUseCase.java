package com.plexus.doodle.domain.ports.in.slot;

import com.plexus.doodle.domain.model.Slot;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface GetUserSlotsUseCase {
	Page<Slot> getUserSlots(Long usuarioId, Pageable pageable);
}
