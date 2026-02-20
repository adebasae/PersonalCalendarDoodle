package com.plexus.doodle.domain.model.vo;

import java.time.LocalDateTime;

import static com.plexus.doodle.domain.constants.ErrorMessages.TIMES_NO_NULL;
import static com.plexus.doodle.domain.constants.ErrorMessages.VALIDATE_TIME_RANGE;

public record TimeRange(LocalDateTime startTime, LocalDateTime endTime) {
	public TimeRange {
		if (startTime == null || endTime == null) {
			throw new IllegalArgumentException(TIMES_NO_NULL);
		}
		if (!endTime.isAfter(startTime)) {
			throw new IllegalArgumentException(VALIDATE_TIME_RANGE);
		}
	}

	public boolean isValid() {
		return this.endTime.isAfter(this.startTime);
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof TimeRange other))
			return false;
		return this.startTime.equals(other.startTime) && this.endTime.equals(other.endTime);
	}

	@Override
	public String toString() {
		return "TimeRange{" + "startTime=" + this.startTime + ", endTime=" + this.endTime + '}';
	}
}
