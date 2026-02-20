package com.plexus.doodle.application.service.slot;

import com.plexus.doodle.domain.exception.SlotNotFoundException;
import com.plexus.doodle.domain.ports.in.slot.DeleteSlotUseCase;
import com.plexus.doodle.domain.ports.out.slot.SlotPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DeleteSlotUseCaseImpl implements DeleteSlotUseCase {

	private final SlotPort slotPort;

	@Override
	@Transactional
	public void deleteSlot(Long slotId) {
		if (!this.slotPort.existsById(slotId)) {
			throw new SlotNotFoundException(slotId);
		}
		this.slotPort.deleteById(slotId);
	}
}
