package com.plexus.doodle.infrastructure.adapter.out.persistence.adapter;

import com.plexus.doodle.domain.model.Meeting;
import com.plexus.doodle.domain.ports.out.meeting.MeetingPort;
import com.plexus.doodle.infrastructure.adapter.out.persistence.entity.MeetingEntity;
import com.plexus.doodle.infrastructure.adapter.out.persistence.mapper.MeetingMapper;
import com.plexus.doodle.infrastructure.adapter.out.persistence.repository.ReunionJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class MeetingPersistenceAdapter implements MeetingPort {
	private final ReunionJpaRepository repository;
	private final MeetingMapper mapper;
	@Override
	public Meeting save(Meeting meeting) {
		final MeetingEntity entity = this.mapper.toEntity(meeting);
		final MeetingEntity savedEntity = this.repository.save(entity);
		return this.mapper.toDomain(savedEntity);
	}
	@Override
	public Optional<Meeting> findById(Long id) {
		return this.repository.findById(id).map(this.mapper::toDomain);
	}
	@Override
	public List<Meeting> findAll() {
		return this.repository.findAll().stream().map(this.mapper::toDomain).collect(Collectors.toList());
	}
	@Override
	public void deleteById(Long id) {
    this.repository.deleteById(id);
	}
	@Override
	public boolean existsById(Long id) {
		return this.repository.existsById(id);
	}
	@Override
	public Optional<Meeting> findByTitle(String title) {
		return this.repository.findByTitle(title).map(this.mapper::toDomain);
	}
}
