package com.plexus.doodle.domain.ports.out.meeting;

import com.plexus.doodle.domain.model.Meeting;

import java.util.List;
import java.util.Optional;

public interface MeetingPort {
	Meeting save(Meeting meeting);
	Optional<Meeting> findById(Long id);
	List<Meeting> findAll();
	void deleteById(Long id);
	boolean existsById(Long id);
	Optional<Meeting> findByTitle(String title);
}
