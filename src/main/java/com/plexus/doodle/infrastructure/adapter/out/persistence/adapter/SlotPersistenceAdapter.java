package com.plexus.doodle.infrastructure.adapter.out.persistence.adapter;

import com.plexus.doodle.domain.exception.UserNotFoundException;
import com.plexus.doodle.domain.model.Slot;
import com.plexus.doodle.domain.model.SlotStatus;
import com.plexus.doodle.domain.ports.out.slot.SlotPort;
import com.plexus.doodle.infrastructure.adapter.out.persistence.entity.MeetingEntity;
import com.plexus.doodle.infrastructure.adapter.out.persistence.entity.SlotEntity;
import com.plexus.doodle.infrastructure.adapter.out.persistence.entity.UserEntity;
import com.plexus.doodle.infrastructure.adapter.out.persistence.mapper.SlotMapper;
import com.plexus.doodle.infrastructure.adapter.out.persistence.repository.ReunionJpaRepository;
import com.plexus.doodle.infrastructure.adapter.out.persistence.repository.SlotJpaRepository;
import com.plexus.doodle.infrastructure.adapter.out.persistence.repository.UsuarioJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class SlotPersistenceAdapter implements SlotPort {

	private final SlotJpaRepository repository;
	private final UsuarioJpaRepository usuarioRepository;
	private final ReunionJpaRepository reunionRepository;
	private final SlotMapper slotMapper;

	@Override
	public Slot save(Slot slot) {
		final SlotEntity entity = this.toEntity(slot);
		final SlotEntity savedEntity = this.repository.save(entity);
		return this.toDomain(savedEntity);
	}

	@Override
	public Optional<Slot> findById(Long id) {
		return this.repository.findById(id).map(this::toDomain);
	}

	@Override
	public Page<Slot> findByUsuarioId(Long usuarioId, Pageable pageable) {
		final Page<SlotEntity> entityPage = this.repository.findByUserId(usuarioId, pageable);
		final List<Slot> slots = entityPage.getContent().stream().map(this::toDomain).collect(Collectors.toList());
		return new PageImpl<>(slots, pageable, entityPage.getTotalElements());
	}

	@Override
	public List<Slot> findByMeetingId(Long meetingId) {
		final SlotEntity entity = this.repository.findByMeetingId(meetingId);
		return entity != null ? List.of(this.toDomain(entity)) : List.of();
	}

	@Override
	public List<Slot> findByUserIdAndStatusAndTimeRange(Long usuarioId, SlotStatus status, LocalDateTime startTime,
			LocalDateTime endTime) {
		return this.repository.findByUserIdAndStatusAndTimeRange(usuarioId, status, startTime, endTime).stream()
				.map(this::toDomain).collect(Collectors.toList());
	}

	@Override
	public List<Slot> findOverlappingSlots(Long usuarioId, LocalDateTime startTime, LocalDateTime endTime) {
		return this.repository.findOverlappingSlots(usuarioId, startTime, endTime).stream().map(this::toDomain)
				.collect(Collectors.toList());
	}

	@Override
	public void deleteById(Long id) {
		this.repository.deleteById(id);
	}

	@Override
	public boolean existsById(Long id) {
		return this.repository.existsById(id);
	}

	private Slot toDomain(SlotEntity entity) {
		return this.slotMapper.toDomain(entity);
	}

	private SlotEntity toEntity(Slot domain) {
		final UserEntity user = this.usuarioRepository.findById(domain.getUserId())
				.orElseThrow(() -> new UserNotFoundException(domain.getUserId()));

		final MeetingEntity meeting = Optional.ofNullable(domain.getEventId()).flatMap(this.reunionRepository::findById)
				.orElse(null);

		return this.slotMapper.toEntity(domain, user, meeting);
	}
}
