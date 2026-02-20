package com.plexus.doodle.application.service.user;

import com.plexus.doodle.domain.exception.UserNotFoundException;
import com.plexus.doodle.domain.model.User;
import com.plexus.doodle.domain.ports.in.user.GetUserUseCase;
import com.plexus.doodle.domain.ports.out.user.UserPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GetUserUseCaseImpl implements GetUserUseCase {
	private final UserPort userPort;
	@Override
	@Transactional(readOnly = true)
	public User getUser(Long userId) {
		return this.userPort.findById(userId).orElseThrow(() -> new UserNotFoundException(userId));
	}
}
