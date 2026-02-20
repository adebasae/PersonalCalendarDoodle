package com.plexus.doodle.application.service.slot;

import com.plexus.doodle.domain.exception.UserNotFoundException;
import com.plexus.doodle.domain.model.Slot;
import com.plexus.doodle.domain.model.SlotStatus;
import com.plexus.doodle.domain.ports.in.slot.GetFreeSlotsByTimeFrameUseCase;
import com.plexus.doodle.domain.ports.out.slot.SlotPort;
import com.plexus.doodle.domain.ports.out.user.UserPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GetFreeSlotsByTimeFrameUseCaseImpl implements GetFreeSlotsByTimeFrameUseCase {

	private final SlotPort slotPort;
	private final UserPort userPort;

	@Override
	@Transactional(readOnly = true)
	public List<Slot> getFreeSlots(Long userId, LocalDateTime startTime, LocalDateTime endTime) {
		if (!this.userPort.existsById(userId)) {
			throw new UserNotFoundException(userId);
		}

		return this.slotPort.findByUserIdAndStatusAndTimeRange(userId, SlotStatus.FREE, startTime, endTime);
	}
}
