package com.plexus.doodle.infrastructure.adapter.in.web.controller.interfaces.meeting;

import com.plexus.doodle.infrastructure.dto.MeetingDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Meetings", description = "API for meeting management")
@RequestMapping("/api/meetings")
public interface MeetingController {
	@Operation(summary = "Create a new meeting")
	@ApiResponses(value = {@ApiResponse(responseCode = "201", description = "Meeting created successfully"),
			@ApiResponse(responseCode = "400", description = "Invalid data")})
	@PostMapping
	ResponseEntity<MeetingDTO> createMeeting(@Valid @RequestBody MeetingDTO meetingDTO);
	@Operation(summary = "Get meeting by ID")
	@ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Meeting found"),
			@ApiResponse(responseCode = "404", description = "Meeting not found")})
	@GetMapping("/{id}")
	ResponseEntity<MeetingDTO> getMeeting(@PathVariable Long id);
	@Operation(summary = "Update an existing meeting")
	@ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Meeting updated successfully"),
			@ApiResponse(responseCode = "404", description = "Meeting not found")})
	@PutMapping("/{id}")
	ResponseEntity<MeetingDTO> updateMeeting(@PathVariable Long id, @Valid @RequestBody MeetingDTO meetingDTO);
	@Operation(summary = "Delete a meeting")
	@ApiResponses(value = {@ApiResponse(responseCode = "204", description = "Meeting deleted successfully"),
			@ApiResponse(responseCode = "404", description = "Meeting not found")})
	@DeleteMapping("/{id}")
	ResponseEntity<Void> deleteMeeting(@PathVariable Long id);
	@Operation(summary = "Assign a meeting to an existing slot")
	@ApiResponses(value = {@ApiResponse(responseCode = "201", description = "Slot converted to meeting successfully"),
			@ApiResponse(responseCode = "400", description = "Slot is not available or invalid data"),
			@ApiResponse(responseCode = "404", description = "Slot not found")})
	@PostMapping("/convert/{slotId}/{meetingId}")
	ResponseEntity<MeetingDTO> assignMeetingToSlot(@Parameter(description = "Slot ID") @PathVariable Long slotId,
			@Parameter(description = "Meeting ID") @PathVariable Long meetingId);
}
