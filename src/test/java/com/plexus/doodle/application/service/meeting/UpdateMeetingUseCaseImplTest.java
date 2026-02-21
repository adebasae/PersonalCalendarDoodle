package com.plexus.doodle.application.service.meeting;

import com.plexus.doodle.domain.exception.ReunionNotFoundException;
import com.plexus.doodle.domain.model.Meeting;
import com.plexus.doodle.domain.ports.out.meeting.MeetingPort;
import com.plexus.doodle.utilTest.UtilTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static com.plexus.doodle.utilTest.UtilTest.ID_EXIST_DEFAULT;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("UpdateMeetingUseCase Tests")
class UpdateMeetingUseCaseImplTest {

	private static final String ORIGINAL_TITLE = "Original Title";
	private static final String ORIGINAL_DESCRIPTION = "Original Description";
	private static final String NEW_TITLE = "New Title";
	private static final String NEW_DESCRIPTION = "New Description";
	@Mock
	private MeetingPort meetingPort;

	@InjectMocks
	private UpdateMeetingUseCaseImpl updateMeetingUseCase;

	private Meeting existingMeeting;

	@BeforeEach
	void setUp() {
		existingMeeting = UtilTest.buildDefaultMeeting();
		existingMeeting.setTitle(ORIGINAL_TITLE);
		existingMeeting.setDescription(ORIGINAL_DESCRIPTION);
	}

	@Nested
	@DisplayName("Successful Update Tests")
	class SuccessfulUpdateTests {

		@Test
		@DisplayName("Should update meeting title when provided")
		void shouldUpdateMeetingTitleWhenProvided() {
			Meeting updateData = new Meeting();
			updateData.setTitle(NEW_TITLE);

			when(meetingPort.findById(ID_EXIST_DEFAULT)).thenReturn(Optional.of(existingMeeting));
			when(meetingPort.save(any(Meeting.class))).thenAnswer(invocation -> invocation.getArgument(0));

			Meeting result = updateMeetingUseCase.updateMeeting(ID_EXIST_DEFAULT, updateData);

			assertEquals(NEW_TITLE, result.getTitle());
			assertEquals(ORIGINAL_DESCRIPTION, result.getDescription());
			verify(meetingPort).save(existingMeeting);
		}

		@Test
		@DisplayName("Should update meeting description when provided")
		void shouldUpdateMeetingDescriptionWhenProvided() {
			Meeting updateData = new Meeting();
			updateData.setDescription(NEW_DESCRIPTION);

			when(meetingPort.findById(ID_EXIST_DEFAULT)).thenReturn(Optional.of(existingMeeting));
			when(meetingPort.save(any(Meeting.class))).thenAnswer(invocation -> invocation.getArgument(0));

			Meeting result = updateMeetingUseCase.updateMeeting(ID_EXIST_DEFAULT, updateData);

			assertEquals(ORIGINAL_TITLE, result.getTitle());
			assertEquals(NEW_DESCRIPTION, result.getDescription());
			verify(meetingPort).save(existingMeeting);
		}

		@Test
		@DisplayName("Should update meeting user count when provided")
		void shouldUpdateMeetingUserCountWhenProvided() {
			Meeting updateData = new Meeting();
			updateData.setUserCount(10);

			when(meetingPort.findById(ID_EXIST_DEFAULT)).thenReturn(Optional.of(existingMeeting));
			when(meetingPort.save(any(Meeting.class))).thenAnswer(invocation -> invocation.getArgument(0));

			Meeting result = updateMeetingUseCase.updateMeeting(ID_EXIST_DEFAULT, updateData);

			assertEquals(10, result.getUserCount());
			verify(meetingPort).save(existingMeeting);
		}

		@Test
		@DisplayName("Should not update fields when values are null")
		void shouldNotUpdateFieldsWhenValuesAreNull() {
			Meeting updateData = new Meeting();

			when(meetingPort.findById(ID_EXIST_DEFAULT)).thenReturn(Optional.of(existingMeeting));
			when(meetingPort.save(any(Meeting.class))).thenAnswer(invocation -> invocation.getArgument(0));

			Meeting result = updateMeetingUseCase.updateMeeting(ID_EXIST_DEFAULT, updateData);

			assertEquals(ORIGINAL_TITLE, result.getTitle());
			assertEquals(ORIGINAL_DESCRIPTION, result.getDescription());
			assertEquals(5, result.getUserCount());
			verify(meetingPort).save(existingMeeting);
		}
	}

	@Nested
	@DisplayName("Meeting Not Found Tests")
	class MeetingNotFoundTests {

		@Test
		@DisplayName("Should throw ReunionNotFoundException when meeting does not exist")
		void shouldThrowExceptionWhenMeetingDoesNotExist() {
			Meeting updateData = new Meeting();
			updateData.setTitle(NEW_TITLE);

			when(meetingPort.findById(999L)).thenReturn(Optional.empty());

			assertThrows(ReunionNotFoundException.class, () -> updateMeetingUseCase.updateMeeting(999L, updateData));
			verify(meetingPort, never()).save(any());
		}
	}
}
