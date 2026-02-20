package com.plexus.doodle.infrastructure.adapter.in.web.controller.interfaces.slot;

import com.plexus.doodle.infrastructure.dto.SlotDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Tag(name = "Slots", description = "API for time slot management")
@RequestMapping("/api/slots")
public interface SlotController {

	@Operation(summary = "Create a new slot")
	@ApiResponses(value = {@ApiResponse(responseCode = "201", description = "Slot created successfully"),
			@ApiResponse(responseCode = "400", description = "Invalid data or slot overlaps with an existing one"),
			@ApiResponse(responseCode = "404", description = "User not found")})
	@PostMapping
	ResponseEntity<SlotDTO> createSlot(@Valid @RequestBody SlotDTO slotDTO);

	@Operation(summary = "Delete a slot")
	@ApiResponses(value = {@ApiResponse(responseCode = "204", description = "Slot deleted successfully"),
			@ApiResponse(responseCode = "404", description = "Slot not found")})
	@DeleteMapping("/{id}")
	ResponseEntity<Void> deleteSlot(@PathVariable Long id);

	@Operation(summary = "Get user slots with pagination")
	@ApiResponse(responseCode = "200", description = "Slots retrieved successfully")
	@GetMapping("/user/{userId}")
	ResponseEntity<Page<SlotDTO>> getUserSlots(@Parameter(description = "User ID") @PathVariable Long userId,
			@Parameter(description = "Pagination parameters") Pageable pageable);

	@Operation(summary = "Search for free slots in a time range")
	@ApiResponse(responseCode = "200", description = "Free slots retrieved successfully")
	@GetMapping("/free")
	ResponseEntity<List<SlotDTO>> getFreeSlots(@Parameter(description = "User ID") @RequestParam Long userId,
			@Parameter(description = "Start date/time") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
			@Parameter(description = "End date/time") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime);

	@Operation(summary = "Mark a slot as busy")
	@ApiResponse(responseCode = "200", description = "Slot marked as busy successfully")
	@PatchMapping("/{id}/busy")
	ResponseEntity<SlotDTO> markSlotAsBusy(@PathVariable Long id);

	@Operation(summary = "Mark a slot as free")
	@ApiResponse(responseCode = "200", description = "Slot marked as free successfully")
	@PatchMapping("/{id}/free")
	ResponseEntity<SlotDTO> markSlotAsFree(@PathVariable Long id);
}