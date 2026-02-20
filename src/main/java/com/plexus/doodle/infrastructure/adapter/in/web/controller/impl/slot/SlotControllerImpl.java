package com.plexus.doodle.infrastructure.adapter.in.web.controller.impl.slot;

import com.plexus.doodle.domain.model.Slot;
import com.plexus.doodle.domain.ports.in.slot.*;
import com.plexus.doodle.infrastructure.adapter.in.web.controller.interfaces.slot.SlotController;
import com.plexus.doodle.infrastructure.dto.SlotDTO;
import com.plexus.doodle.infrastructure.dto.SlotDTOMapper;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class SlotControllerImpl implements SlotController {

	private final CreateSlotUseCase createSlotUseCase;
	private final DeleteSlotUseCase deleteSlotUseCase;
	private final GetUserSlotsUseCase getUserSlotsUseCase;
	private final GetFreeSlotsByTimeFrameUseCase getFreeSlotsByTimeFrameUseCase;
	private final MarkSlotBusyUseCase markSlotBusyUseCase;
	private final MarkSlotFreeUseCase markSlotFreeUseCase;
	private final SlotDTOMapper mapper;

	@Override
	public ResponseEntity<SlotDTO> createSlot(@Valid SlotDTO slotDTO) {
		final Slot slot = this.mapper.toDomain(slotDTO);
		final Slot createdSlot = this.createSlotUseCase.createSlot(slot);
		return ResponseEntity.status(HttpStatus.CREATED).body(this.mapper.toDTO(createdSlot));
	}

	@Override
	public ResponseEntity<Void> deleteSlot(Long id) {
		this.deleteSlotUseCase.deleteSlot(id);
		return ResponseEntity.noContent().build();
	}

	@Override
	public ResponseEntity<Page<SlotDTO>> getUserSlots(Long usuarioId, Pageable pageable) {
		final Page<Slot> slotsPage = this.getUserSlotsUseCase.getUserSlots(usuarioId, pageable);
		final List<SlotDTO> slotDTOs = slotsPage.getContent().stream().map(this.mapper::toDTO)
				.collect(Collectors.toList());
		final Page<SlotDTO> dtoPage = new PageImpl<>(slotDTOs, pageable, slotsPage.getTotalElements());
		return ResponseEntity.ok(dtoPage);
	}

	@Override
	public ResponseEntity<List<SlotDTO>> getFreeSlots(Long usuarioId, LocalDateTime startTime, LocalDateTime endTime) {
		final List<Slot> freeSlots = this.getFreeSlotsByTimeFrameUseCase.getFreeSlots(usuarioId, startTime, endTime);
		final List<SlotDTO> slotDTOs = freeSlots.stream().map(this.mapper::toDTO).collect(Collectors.toList());
		return ResponseEntity.ok(slotDTOs);
	}

	@Override
	public ResponseEntity<SlotDTO> markSlotAsBusy(Long id) {
		final Slot slot = this.markSlotBusyUseCase.markSlotAsBusy(id);
		return ResponseEntity.ok(this.mapper.toDTO(slot));
	}

	@Override
	public ResponseEntity<SlotDTO> markSlotAsFree(Long id) {
		final Slot slot = this.markSlotFreeUseCase.markSlotAsFree(id);
		return ResponseEntity.ok(this.mapper.toDTO(slot));
	}
}
