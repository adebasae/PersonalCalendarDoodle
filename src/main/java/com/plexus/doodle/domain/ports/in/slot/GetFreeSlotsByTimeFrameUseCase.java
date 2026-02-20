package com.plexus.doodle.domain.ports.in.slot;

import com.plexus.doodle.domain.model.Slot;

import java.time.LocalDateTime;
import java.util.List;

public interface GetFreeSlotsByTimeFrameUseCase {
	List<Slot> getFreeSlots(Long userId, LocalDateTime startTime, LocalDateTime endTime);
}
