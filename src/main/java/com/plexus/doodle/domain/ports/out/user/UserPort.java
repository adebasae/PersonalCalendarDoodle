package com.plexus.doodle.domain.ports.out.user;

import com.plexus.doodle.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserPort {
	User save(User user);
	Optional<User> findById(Long id);
	Optional<User> findByEmail(String email);
	List<User> findAll();
	boolean existsById(Long id);
	void deleteById(Long id);
}
