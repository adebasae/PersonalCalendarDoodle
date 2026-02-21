package com.plexus.doodle.infrastructure.adapter.in.kafka.listener;

import com.plexus.doodle.domain.ports.in.slot.AssignMeetingUseCase;
import com.plexus.doodle.infrastructure.adapter.out.kafka.producer.avro.AssignMeetingToSlotEventAvro;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class AssignMeetingToSlotKafkaListener {

	private final AssignMeetingUseCase assignMeetingUseCase;

	@KafkaListener(topics = "assign-meeting-to-slot", groupId = "${spring.kafka.consumer.group-id:calendar-doodle-group}")
	@Transactional
	public void handleAssignMeetingToSlotEvent(AssignMeetingToSlotEventAvro event) {
		log.info("Received AssignMeetingToSlotEvent:  meetingId={}, slotId={}", event.getMeetingId(),
				event.getSlotId());
		try {
			this.assignMeetingUseCase.assignMeetingToSlot(event.getSlotId(), event.getMeetingId());
		} catch (final Exception e) {
			log.error("Error processing AssignMeetingToSlotEvent: error={}", e.getMessage(), e);
			throw e;
		}
	}
}
