package com.plexus.doodle.domain.event;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("AssignMeetingToSlotEvent Tests")
class AssignMeetingToSlotEventTest {

	@Nested
	@DisplayName("Builder Tests")
	class BuilderTests {

		@Test
		@DisplayName("Should create event with builder")
		void shouldCreateEventWithBuilder() {
			LocalDateTime createdAt = LocalDateTime.now();

			AssignMeetingToSlotEvent event = AssignMeetingToSlotEvent.builder().eventId("test-event-id").meetingId(1L)
					.slotId(2L).createdAt(createdAt).build();

			assertEquals("test-event-id", event.getEventId());
			assertEquals(1L, event.getMeetingId());
			assertEquals(2L, event.getSlotId());
			assertEquals(createdAt, event.getCreatedAt());
		}
	}

	@Nested
	@DisplayName("Getters and Setters Tests")
	class GettersSettersTests {

		@Test
		@DisplayName("Should set and get all properties correctly")
		void shouldSetAndGetAllProperties() {
			LocalDateTime createdAt = LocalDateTime.now();

			AssignMeetingToSlotEvent event = new AssignMeetingToSlotEvent();
			event.setEventId("event-123");
			event.setMeetingId(1L);
			event.setSlotId(2L);
			event.setCreatedAt(createdAt);

			assertEquals("event-123", event.getEventId());
			assertEquals(1L, event.getMeetingId());
			assertEquals(2L, event.getSlotId());
			assertEquals(createdAt, event.getCreatedAt());
		}
	}

	@Nested
	@DisplayName("Constructor Tests")
	class ConstructorTests {

		@Test
		@DisplayName("Should create event with no-args constructor")
		void shouldCreateEventWithNoArgsConstructor() {
			AssignMeetingToSlotEvent event = new AssignMeetingToSlotEvent();

			assertNull(event.getEventId());
			assertNull(event.getMeetingId());
			assertNull(event.getSlotId());
			assertNull(event.getCreatedAt());
		}

		@Test
		@DisplayName("Should create event with all-args constructor")
		void shouldCreateEventWithAllArgsConstructor() {
			LocalDateTime createdAt = LocalDateTime.now();

			AssignMeetingToSlotEvent event = new AssignMeetingToSlotEvent("event-456", 1L, 2L, createdAt);

			assertEquals("event-456", event.getEventId());
			assertEquals(1L, event.getMeetingId());
			assertEquals(2L, event.getSlotId());
			assertEquals(createdAt, event.getCreatedAt());
		}
	}

	@Nested
	@DisplayName("Equality Tests")
	class EqualityTests {

		@Test
		@DisplayName("Should be equal when all fields are equal")
		void shouldBeEqualWhenAllFieldsAreEqual() {
			LocalDateTime createdAt = LocalDateTime.of(2024, 3, 1, 10, 0);

			AssignMeetingToSlotEvent event1 = AssignMeetingToSlotEvent.builder().eventId("event-123").meetingId(1L)
					.slotId(2L).createdAt(createdAt).build();

			AssignMeetingToSlotEvent event2 = AssignMeetingToSlotEvent.builder().eventId("event-123").meetingId(1L)
					.slotId(2L).createdAt(createdAt).build();

			assertEquals(event1, event2);
		}

		@Test
		@DisplayName("Should not be equal when event ids are different")
		void shouldNotBeEqualWhenEventIdsAreDifferent() {
			LocalDateTime createdAt = LocalDateTime.of(2024, 3, 1, 10, 0);

			AssignMeetingToSlotEvent event1 = AssignMeetingToSlotEvent.builder().eventId("event-123").meetingId(1L)
					.slotId(2L).createdAt(createdAt).build();

			AssignMeetingToSlotEvent event2 = AssignMeetingToSlotEvent.builder().eventId("event-456").meetingId(1L)
					.slotId(2L).createdAt(createdAt).build();

			assertNotEquals(event1, event2);
		}
	}
}
