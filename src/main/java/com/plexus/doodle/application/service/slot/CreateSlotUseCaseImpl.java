package com.plexus.doodle.application.service.slot;

import com.plexus.doodle.domain.exception.SlotOverlapException;
import com.plexus.doodle.domain.exception.UserNotFoundException;
import com.plexus.doodle.domain.model.Slot;
import com.plexus.doodle.domain.ports.in.slot.CreateSlotUseCase;
import com.plexus.doodle.domain.ports.out.slot.SlotPort;
import com.plexus.doodle.domain.ports.out.user.UserPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CreateSlotUseCaseImpl implements CreateSlotUseCase {

	private static final String THE_SLOT_OVERLAPS_WITH_AN_EXISTING_SLOT = "The slot overlaps with an existing slot";
	private final SlotPort slotPort;
	private final UserPort userPort;

	@Override
	@Transactional
	public Slot createSlot(Slot slot) {

		slot.validateSlot();
		this.validExistId(slot);
		this.validateNoOverlappingSlots(slot);

		slot.setCreatedAt(LocalDateTime.now());
		slot.setUpdatedAt(LocalDateTime.now());

		return this.slotPort.save(slot);
	}

	private void validExistId(Slot slot) {
		if (!this.userPort.existsById(slot.getUserId())) {
			throw new UserNotFoundException(slot.getUserId());
		}
	}

	/**
	 * Validates that there are no overlaps between the provided slot and the
	 * existing slots for the same user in the specified date range.
	 *
	 * @param slot
	 *            the slot to validate
	 * @throws SlotOverlapException
	 *             if there is at least one overlap with another slot
	 */
	private void validateNoOverlappingSlots(Slot slot) {
		final List<Slot> overlappingSlots = this.slotPort.findOverlappingSlots(slot.getUserId(),
				slot.getTimeRangeVo().startTime(), slot.getTimeRangeVo().endTime());
		if (!overlappingSlots.isEmpty()) {
			throw new SlotOverlapException(THE_SLOT_OVERLAPS_WITH_AN_EXISTING_SLOT);
		}
	}
}
