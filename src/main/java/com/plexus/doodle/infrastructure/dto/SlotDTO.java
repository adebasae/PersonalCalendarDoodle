package com.plexus.doodle.infrastructure.dto;

import com.plexus.doodle.domain.model.SlotStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Schema(description = "Time Slot DTO")
public record SlotDTO(
		@NotNull(message = "User id required") @Schema(description = "User id from slot", example = "1", required = true) Long userId,
		@NotNull(message = "Init time required") @Schema(description = "Slot init time", example = "2026-02-20T10:00:00", required = true) LocalDateTime startTime,
		@NotNull(message = "End time required") @Schema(description = "Slot end time", example = "2026-02-20T11:00:00", required = true) LocalDateTime endTime,
		@Schema(description = "Slot state", example = "FREE", defaultValue = "FREE") SlotStatus status,
		@Schema(description = "Id meeting associated", example = "1") Long meetingId) {
}

