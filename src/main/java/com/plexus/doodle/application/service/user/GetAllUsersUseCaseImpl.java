package com.plexus.doodle.application.service.user;

import com.plexus.doodle.domain.model.User;
import com.plexus.doodle.domain.ports.in.user.GetAllUsersUseCase;
import com.plexus.doodle.domain.ports.out.user.UserPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GetAllUsersUseCaseImpl implements GetAllUsersUseCase {
	private final UserPort userPort;
	@Override
	@Transactional(readOnly = true)
	public List<User> getAllUsers() {
		return this.userPort.findAll();
	}
}
