package com.plexus.doodle.domain.ports.out.slot;

import com.plexus.doodle.domain.model.Slot;
import com.plexus.doodle.domain.model.SlotStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface SlotPort {
	Slot save(Slot slot);
	Optional<Slot> findById(Long id);
	Page<Slot> findByUsuarioId(Long usuarioId, Pageable pageable);

	List<Slot> findByMeetingId(Long meetingId);

	List<Slot> findByUserIdAndStatusAndTimeRange(Long usuarioId, SlotStatus status, LocalDateTime startTime,
			LocalDateTime endTime);
	List<Slot> findOverlappingSlots(Long usuarioId, LocalDateTime startTime, LocalDateTime endTime);
	void deleteById(Long id);
	boolean existsById(Long id);
}
