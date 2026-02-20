package com.plexus.doodle.application.service.slot;

import com.plexus.doodle.domain.exception.SlotNotFoundException;
import com.plexus.doodle.domain.model.Slot;
import com.plexus.doodle.domain.ports.in.slot.MarkSlotBusyUseCase;
import com.plexus.doodle.domain.ports.out.slot.SlotPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MarkSlotBusyUseCaseImpl implements MarkSlotBusyUseCase {

	private final SlotPort slotPort;

	@Override
	@Transactional
	public Slot markSlotAsBusy(Long slotId) {
		final Slot slot = this.slotPort.findById(slotId).orElseThrow(() -> new SlotNotFoundException(slotId));

		slot.markAsBusy();

		return this.slotPort.save(slot);
	}
}
