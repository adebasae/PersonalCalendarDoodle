package com.plexus.doodle.infrastructure.adapter.out.kafka.producer;

import com.plexus.doodle.domain.event.AssignMeetingToSlotEvent;
import com.plexus.doodle.domain.ports.out.event.EventPublisherPort;
import com.plexus.doodle.infrastructure.adapter.out.kafka.producer.avro.AssignMeetingToSlotEventAvro;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaEventPublisherAdapter implements EventPublisherPort {

	@Value("${spring.kafka.queue.out.name:assign-meeting-to-slot}")
	private String assignMeetingTopic;

	private final KafkaTemplate<String, AssignMeetingToSlotEventAvro> kafkaTemplate;

	@Override
	public void publishAssignMeetingToSlotEvent(AssignMeetingToSlotEvent event) {
		log.info("Publishing AssignMeetingToSlotEvent: meetingId={}, slotId={}", event.getMeetingId(),
				event.getSlotId());
		final AssignMeetingToSlotEventAvro avroEvent = new AssignMeetingToSlotEventAvro();
		avroEvent.setMeetingId(event.getMeetingId());
		avroEvent.setSlotId(event.getSlotId());
		this.kafkaTemplate.send(this.assignMeetingTopic, event.getEventId(), avroEvent).whenComplete((result, ex) -> {
			if (ex == null) {
				log.info("Event published successfully: {}", event.getEventId());
			} else {
				log.error("Failed to publish event: {}", event.getEventId(), ex);
			}
		});
	}
}
