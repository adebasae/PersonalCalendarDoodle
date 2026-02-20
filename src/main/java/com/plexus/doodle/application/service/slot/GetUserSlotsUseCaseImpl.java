package com.plexus.doodle.application.service.slot;

import com.plexus.doodle.domain.exception.UserNotFoundException;
import com.plexus.doodle.domain.model.Slot;
import com.plexus.doodle.domain.ports.in.slot.GetUserSlotsUseCase;
import com.plexus.doodle.domain.ports.out.slot.SlotPort;
import com.plexus.doodle.domain.ports.out.user.UserPort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GetUserSlotsUseCaseImpl implements GetUserSlotsUseCase {

	private final SlotPort slotPort;
	private final UserPort userPort;

	@Override
	@Transactional(readOnly = true)
	public Page<Slot> getUserSlots(Long userId, Pageable pageable) {
		if (!this.userPort.existsById(userId)) {
			throw new UserNotFoundException(userId);
		}
		return this.slotPort.findByUsuarioId(userId, pageable);
	}
}
