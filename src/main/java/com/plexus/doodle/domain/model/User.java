package com.plexus.doodle.domain.model;

import com.plexus.doodle.domain.constants.ErrorMessages;
import com.plexus.doodle.domain.exception.InvalidSlotException;
import com.plexus.doodle.domain.exception.InvalidUserException;
import com.plexus.doodle.domain.model.vo.EmailVO;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static com.plexus.doodle.domain.constants.ErrorMessages.SLOT_REQUIRED;

public class User {
	private Long id;
	private String name;
	private EmailVO emailVO;
	private LocalDateTime createdAt;
	private final List<Long> slots = new ArrayList<>();

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public EmailVO getEmailVO() {
		return this.emailVO;
	}

	public void setEmailVO(EmailVO emailVO) {
		this.emailVO = emailVO;
	}

	public LocalDateTime getCreatedAt() {
		return this.createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public List<Long> getSlots() {
		return new ArrayList<>(this.slots);
	}

	public void addSlotId(Long slotId) {
		if (slotId == null) {
			throw new InvalidSlotException(SLOT_REQUIRED);
		}
		this.slots.add(slotId);
	}

	public void removeSlotId(Long slotId) {
		this.slots.remove(slotId);
	}
	public void validateUser() {
		this.validateUserName();
		this.validateEmail();
	}

	private boolean isValidName() {
		return this.name != null && !this.name.isBlank();
	}

	private boolean isValidEmail() {
		return this.emailVO != null && this.emailVO.isValid();
	}

	private void validateUserName() {
		if (!this.isValidName()) {
			throw new InvalidUserException(ErrorMessages.USER_NAME_REQUIRED);
		}
	}

	private void validateEmail() {
		if (!this.isValidEmail()) {
			throw new InvalidUserException(ErrorMessages.USER_EMAIL_REQUIRED);
		}
	}
}
