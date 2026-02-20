package com.plexus.doodle.infrastructure.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "User DTO")
public record UserDTO(
		@NotBlank(message = "Username is required") @Schema(description = "Username", example = "Juan Pérez") String name,
		@NotBlank(message = "Email is required") @Email(message = "Email should be valid") @Schema(description = "User Email", example = "juan.perez@example.com") String email) {
}
