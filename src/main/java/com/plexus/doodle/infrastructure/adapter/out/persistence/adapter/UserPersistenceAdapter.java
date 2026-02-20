package com.plexus.doodle.infrastructure.adapter.out.persistence.adapter;

import com.plexus.doodle.domain.model.User;
import com.plexus.doodle.domain.ports.out.user.UserPort;
import com.plexus.doodle.infrastructure.adapter.out.persistence.entity.UserEntity;
import com.plexus.doodle.infrastructure.adapter.out.persistence.mapper.UserMapper;
import com.plexus.doodle.infrastructure.adapter.out.persistence.repository.UsuarioJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class UserPersistenceAdapter implements UserPort {
	private final UsuarioJpaRepository repository;
	private final UserMapper mapper;
	@Override
	public User save(User user) {
		final UserEntity entity = this.mapper.toEntity(user);
		final UserEntity savedEntity = this.repository.save(entity);
		return this.mapper.toDomain(savedEntity);
	}
	@Override
	public Optional<User> findById(Long id) {
		return this.repository.findById(id).map(this.mapper::toDomain);
	}
	@Override
	public Optional<User> findByEmail(String email) {
		return this.repository.findByEmail(email).map(this.mapper::toDomain);
	}
	@Override
	public List<User> findAll() {
		return this.repository.findAll().stream().map(this.mapper::toDomain).collect(Collectors.toList());
	}
	@Override
	public boolean existsById(Long id) {
		return this.repository.existsById(id);
	}
	@Override
	public void deleteById(Long id) {
		this.repository.deleteById(id);
	}
}
