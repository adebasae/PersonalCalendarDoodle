package com.plexus.doodle.domain.model;

import com.plexus.doodle.domain.exception.InvalidSlotException;
import com.plexus.doodle.domain.model.vo.TimeRange;

import java.time.LocalDateTime;

import static com.plexus.doodle.domain.constants.ErrorMessages.THE_USER_IS_REQUIRED;
import static com.plexus.doodle.domain.constants.ErrorMessages.VALIDATE_TIME_RANGE;

public class Slot {

	private Long id;
	private Long userId;
	private TimeRange timeRangeVo;
	private SlotStatus status = SlotStatus.FREE;
	private Long eventId;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getUserId() {
		return this.userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public TimeRange getTimeRangeVo() {
		return this.timeRangeVo;
	}

	public void setTimeRangeVo(TimeRange timeRangeVo) {
		this.timeRangeVo = timeRangeVo;
	}

	public SlotStatus getStatus() {
		return this.status;
	}

	public void setStatus(SlotStatus status) {
		this.status = status;
	}

	public Long getEventId() {
		return this.eventId;
	}

	public void setEventId(Long eventId) {
		this.eventId = eventId;
	}

	public LocalDateTime getCreatedAt() {
		return this.createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return this.updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public void validateSlot() {
		this.validateTimeRange();
		this.validateUser();
	}

	private void validateTimeRange() {
		if (!this.isValidTimeRange()) {
			throw new InvalidSlotException(VALIDATE_TIME_RANGE);
		}
	}

	private void validateUser() {
		if (!this.isValidUser()) {
			throw new InvalidSlotException(THE_USER_IS_REQUIRED);
		}
	}

	public void validateFreeSlot() {
		if (!this.isFree()) {
			throw new InvalidSlotException(THE_USER_IS_REQUIRED);
		}
	}

	private boolean isValidUser() {
		return this.userId != null && this.userId > 0;
	}

	private boolean isValidTimeRange() {
		return this.timeRangeVo != null && this.timeRangeVo.isValid();
	}

	public void markAsBusy() {
		this.status = SlotStatus.BUSY;
		this.updatedAt = LocalDateTime.now();
	}

	public void markAsFree() {
		this.status = SlotStatus.FREE;
		this.eventId = null;
		this.updatedAt = LocalDateTime.now();
	}

	public void assignMeeting(Long meetingId) {
		this.eventId = meetingId;
		this.markAsBusy();
	}

	private boolean isFree() {
		return this.status == SlotStatus.FREE;
	}

}
