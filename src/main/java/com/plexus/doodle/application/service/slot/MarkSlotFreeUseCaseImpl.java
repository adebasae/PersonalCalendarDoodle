package com.plexus.doodle.application.service.slot;

import com.plexus.doodle.domain.exception.SlotNotFoundException;
import com.plexus.doodle.domain.model.Slot;
import com.plexus.doodle.domain.ports.in.slot.MarkSlotFreeUseCase;
import com.plexus.doodle.domain.ports.out.slot.SlotPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MarkSlotFreeUseCaseImpl implements MarkSlotFreeUseCase {

	private final SlotPort slotPort;

	@Override
	@Transactional
	public Slot markSlotAsFree(Long slotId) {
		final Slot slot = this.slotPort.findById(slotId).orElseThrow(() -> new SlotNotFoundException(slotId));

		slot.markAsFree();

		return this.slotPort.save(slot);
	}
}
