package com.plexus.doodle.application.service.user;

import com.plexus.doodle.domain.exception.InvalidSlotException;
import com.plexus.doodle.domain.model.User;
import com.plexus.doodle.domain.model.vo.EmailVO;
import com.plexus.doodle.domain.ports.in.user.CreateUserUseCase;
import com.plexus.doodle.domain.ports.out.user.UserPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import lombok.RequiredArgsConstructor;
import static com.plexus.doodle.domain.constants.ErrorMessages.THE_EMAIL_IS_REGISTERED_TO_ANOTHER_USER;

@Service
@RequiredArgsConstructor
public class CreateUserUseCaseImpl implements CreateUserUseCase {
	private final UserPort userPort;
	@Override
	@Transactional
	public User createUser(User user) {
		user.validateUser();
		this.validateEmail(user.getEmailVO());
		user.setCreatedAt(LocalDateTime.now());
		return this.userPort.save(user);
	}
	private void validateEmail(EmailVO email) {
		this.userPort.findByEmail(email.value()).ifPresent(existingUser -> {
			throw new InvalidSlotException(THE_EMAIL_IS_REGISTERED_TO_ANOTHER_USER);
		});
	}
}
