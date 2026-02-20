package com.plexus.doodle.domain.model.vo;

import java.util.regex.Pattern;

public record EmailVO(String value) {
	private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

	public boolean isValid() {
		return this.value != null && !this.value.isBlank() && EMAIL_PATTERN.matcher(this.value).matches();
	}
}
