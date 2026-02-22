package com.plexus.doodle.infrastructure.adapter.out.persistence.repository;

import com.plexus.doodle.domain.model.SlotStatus;
import com.plexus.doodle.infrastructure.adapter.out.persistence.entity.SlotEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SlotJpaRepository extends JpaRepository<SlotEntity, Long> {

	List<SlotEntity> findByUserId(Long userId);

	Page<SlotEntity> findByUserId(Long userId, Pageable pageable);
	SlotEntity findByMeetingId(Long meetingId);

	@Query("SELECT s FROM SlotEntity s WHERE s.user.id = :userId " + "AND s.status = :status "
			+ "AND s.startTime >= :startTime " + "AND s.endTime <= :endTime " + "ORDER BY s.startTime")
	List<SlotEntity> findByUserIdAndStatusAndTimeRange(@Param("userId") Long userId, @Param("status") SlotStatus status,
			@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

	@Query("SELECT s FROM SlotEntity s WHERE s.user.id = :userId " + "AND s.startTime < :endTime "
			+ "AND s.endTime > :startTime")
	List<SlotEntity> findOverlappingSlots(@Param("userId") Long userId, @Param("startTime") LocalDateTime startTime,
			@Param("endTime") LocalDateTime endTime);
}
