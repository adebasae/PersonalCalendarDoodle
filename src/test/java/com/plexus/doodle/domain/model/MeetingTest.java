package com.plexus.doodle.domain.model;

import com.plexus.doodle.domain.exception.InvalidMeetingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Meeting Domain Model Tests")
class MeetingTest {

	private Meeting meeting;

	@BeforeEach
	void setUp() {
		meeting = new Meeting();
	}

	@Nested
	@DisplayName("Validation Tests")
	class ValidationTests {

		@Test
		@DisplayName("Should pass validation when meeting has valid title and user count")
		void shouldPassValidationWhenMeetingIsValid() {
			meeting.setTitle("Valid Meeting");
			meeting.setUserCount(5);

			assertDoesNotThrow(() -> meeting.validateMeeting());
		}

		@Test
		@DisplayName("Should throw InvalidMeetingException when title is null")
		void shouldThrowExceptionWhenTitleIsNull() {
			meeting.setTitle(null);
			meeting.setUserCount(5);

			assertThrows(InvalidMeetingException.class, () -> meeting.validateMeeting());
		}

		@Test
		@DisplayName("Should throw InvalidMeetingException when title is blank")
		void shouldThrowExceptionWhenTitleIsBlank() {
			meeting.setTitle("   ");
			meeting.setUserCount(5);

			assertThrows(InvalidMeetingException.class, () -> meeting.validateMeeting());
		}

		@Test
		@DisplayName("Should throw InvalidMeetingException when user count is null")
		void shouldThrowExceptionWhenUserCountIsNull() {
			meeting.setTitle("Valid Meeting");
			meeting.setUserCount(null);

			assertThrows(InvalidMeetingException.class, () -> meeting.validateMeeting());
		}

		@Test
		@DisplayName("Should throw InvalidMeetingException when user count is zero")
		void shouldThrowExceptionWhenUserCountIsZero() {
			meeting.setTitle("Valid Meeting");
			meeting.setUserCount(0);

			assertThrows(InvalidMeetingException.class, () -> meeting.validateMeeting());
		}

		@Test
		@DisplayName("Should throw InvalidMeetingException when user count is negative")
		void shouldThrowExceptionWhenUserCountIsNegative() {
			meeting.setTitle("Valid Meeting");
			meeting.setUserCount(-1);

			assertThrows(InvalidMeetingException.class, () -> meeting.validateMeeting());
		}
	}

	@Nested
	@DisplayName("Slot Management Tests")
	class SlotManagementTests {

		@Test
		@DisplayName("Should add slot id to meeting")
		void shouldAddSlotIdToMeeting() {
			meeting.addSlotId(1L);
			meeting.addSlotId(2L);

			assertEquals(2, meeting.getSlotIds().size());
			assertTrue(meeting.getSlotIds().contains(1L));
			assertTrue(meeting.getSlotIds().contains(2L));
		}

		@Test
		@DisplayName("Should add slot id when slotIds list is null")
		void shouldAddSlotIdWhenSlotIdsIsNull() {
			Meeting newMeeting = new Meeting(1L, "Title", "Description", 5, null, LocalDateTime.now());
			newMeeting.addSlotId(1L);

			assertNotNull(newMeeting.getSlotIds());
			assertEquals(1, newMeeting.getSlotIds().size());
		}

		@Test
		@DisplayName("Should remove slot id from meeting")
		void shouldRemoveSlotIdFromMeeting() {
			meeting.addSlotId(1L);
			meeting.addSlotId(2L);
			meeting.removeSlotId(1L);

			assertEquals(1, meeting.getSlotIds().size());
			assertFalse(meeting.getSlotIds().contains(1L));
			assertTrue(meeting.getSlotIds().contains(2L));
		}

		@Test
		@DisplayName("Should handle remove from null slotIds list")
		void shouldHandleRemoveFromNullSlotIds() {
			Meeting newMeeting = new Meeting(1L, "Title", "Description", 5, null, LocalDateTime.now());

			assertDoesNotThrow(() -> newMeeting.removeSlotId(1L));
		}
	}

	@Nested
	@DisplayName("Getters and Setters Tests")
	class GettersSettersTests {

		@Test
		@DisplayName("Should set and get all properties correctly")
		void shouldSetAndGetAllProperties() {
			LocalDateTime now = LocalDateTime.now();
			ArrayList<Long> slotIds = new ArrayList<>();
			slotIds.add(1L);

			meeting.setId(1L);
			meeting.setTitle("Test Meeting");
			meeting.setDescription("Test Description");
			meeting.setUserCount(10);
			meeting.setSlotIds(slotIds);
			meeting.setCreatedAt(now);

			assertEquals(1L, meeting.getId());
			assertEquals("Test Meeting", meeting.getTitle());
			assertEquals("Test Description", meeting.getDescription());
			assertEquals(10, meeting.getUserCount());
			assertEquals(slotIds, meeting.getSlotIds());
			assertEquals(now, meeting.getCreatedAt());
		}
	}
}
