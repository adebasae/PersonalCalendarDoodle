package com.plexus.doodle.domain.model;

import com.plexus.doodle.domain.exception.InvalidMeetingException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import static com.plexus.doodle.domain.constants.ErrorMessages.INVALID_DATA_MEETING;

@NoArgsConstructor
@AllArgsConstructor
public class Meeting {
	private Long id;
	private String title;
	private String description;
	private Integer userCount;
	private List<Long> slotIds = new ArrayList<>();
	private LocalDateTime createdAt;

	public Long getId() {
		return this.id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTitle() {
		return this.title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return this.description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Integer getUserCount() {
		return this.userCount;
	}
	public void setUserCount(Integer userCount) {
		this.userCount = userCount;
	}
	public List<Long> getSlotIds() {
		return this.slotIds;
	}
	public void setSlotIds(List<Long> slotIds) {
		this.slotIds = slotIds;
	}
	public void addSlotId(Long slotId) {
		if (this.slotIds == null) {
			this.slotIds = new ArrayList<>();
		}
		this.slotIds.add(slotId);
	}
	public void removeSlotId(Long slotId) {
		if (this.slotIds != null) {
			this.slotIds.remove(slotId);
		}
	}
	public LocalDateTime getCreatedAt() {
		return this.createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public void validateMeeting() {
		if (!this.isValid()) {
			throw new InvalidMeetingException(INVALID_DATA_MEETING);
		}
	}
	private boolean isValid() {
		return this.title != null && !this.title.isBlank() && this.userCount != null && this.userCount > 0;
	}
}
