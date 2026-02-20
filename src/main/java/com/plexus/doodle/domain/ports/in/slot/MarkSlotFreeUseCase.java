package com.plexus.doodle.domain.ports.in.slot;

import com.plexus.doodle.domain.model.Slot;

public interface MarkSlotFreeUseCase {
	Slot markSlotAsFree(Long slotId);
}

