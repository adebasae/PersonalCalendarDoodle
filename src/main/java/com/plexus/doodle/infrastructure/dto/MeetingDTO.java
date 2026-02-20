package com.plexus.doodle.infrastructure.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Meeting DTO")
public record MeetingDTO(
		@NotBlank(message = "Title is required") @Schema(description = "Meeting title ", example = "Project review", required = true) String title,
		@Schema(description = "Meeting descripción ", example = "Meeting to review project process") String description,
		@NotNull(message = "User count is required") @Min(value = 1, message = "Should be at least 1 user in the meeting") @Schema(description = "User count", example = "5", required = true) Integer userCount) {
}
