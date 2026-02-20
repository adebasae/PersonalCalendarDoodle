package com.plexus.doodle.infrastructure.adapter.out.persistence.repository;

import com.plexus.doodle.infrastructure.adapter.out.persistence.entity.MeetingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ReunionJpaRepository extends JpaRepository<MeetingEntity, Long> {
	Optional<MeetingEntity> findByTitle(String title);
}
