package com.plexus.doodle.application.service.slot;

import com.plexus.doodle.domain.exception.InvalidSlotException;
import com.plexus.doodle.domain.exception.SlotOverlapException;
import com.plexus.doodle.domain.exception.UserNotFoundException;
import com.plexus.doodle.domain.model.Slot;
import com.plexus.doodle.domain.model.vo.TimeRange;
import com.plexus.doodle.domain.ports.out.slot.SlotPort;
import com.plexus.doodle.domain.ports.out.user.UserPort;
import com.plexus.doodle.utilTest.UtilTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CreateSlotUseCase Tests")
class CreateSlotUseCaseImplTest {

	@Mock
	private SlotPort slotPort;

	@Mock
	private UserPort userPort;

	@InjectMocks
	private CreateSlotUseCaseImpl createSlotUseCase;

	private Slot validSlot;
	private TimeRange validTimeRange;

	@BeforeEach
	void setUp() {
		LocalDateTime startTime = LocalDateTime.now().plusHours(1);
		LocalDateTime endTime = LocalDateTime.now().plusHours(2);
		validTimeRange = new TimeRange(startTime, endTime);

		validSlot = UtilTest.buildDefaultSlot();
	}

	@Nested
	@DisplayName("Successful Creation Tests")
	class SuccessfulCreationTests {

		@Test
		@DisplayName("Should create slot when all data is valid")
		void shouldCreateSlotWhenDataIsValid() {
			when(userPort.existsById(1L)).thenReturn(true);
			when(slotPort.findOverlappingSlots(anyLong(), any(), any())).thenReturn(Collections.emptyList());
			when(slotPort.save(any(Slot.class))).thenAnswer(invocation -> {
				Slot savedSlot = invocation.getArgument(0);
				savedSlot.setId(1L);
				return savedSlot;
			});

			Slot result = createSlotUseCase.createSlot(validSlot);

			assertNotNull(result);
			assertNotNull(result.getCreatedAt());
			assertNotNull(result.getUpdatedAt());
			verify(userPort).existsById(1L);
			verify(slotPort).findOverlappingSlots(anyLong(), any(), any());
			verify(slotPort).save(any(Slot.class));
		}
	}

	@Nested
	@DisplayName("Validation Failure Tests")
	class ValidationFailureTests {

		@Test
		@DisplayName("Should throw InvalidSlotException when user id is null")
		void shouldThrowExceptionWhenUserIdIsNull() {
			validSlot.setUserId(null);

			assertThrows(InvalidSlotException.class, () -> createSlotUseCase.createSlot(validSlot));
			verify(slotPort, never()).save(any());
		}

		@Test
		@DisplayName("Should throw InvalidSlotException when time range is null")
		void shouldThrowExceptionWhenTimeRangeIsNull() {
			validSlot.setTimeRangeVo(null);

			assertThrows(InvalidSlotException.class, () -> createSlotUseCase.createSlot(validSlot));
			verify(slotPort, never()).save(any());
		}
	}

	@Nested
	@DisplayName("User Not Found Tests")
	class UserNotFoundTests {

		@Test
		@DisplayName("Should throw UserNotFoundException when user does not exist")
		void shouldThrowExceptionWhenUserDoesNotExist() {
			when(userPort.existsById(UtilTest.ID_EXIST_DEFAULT)).thenReturn(false);

			assertThrows(UserNotFoundException.class, () -> createSlotUseCase.createSlot(validSlot));
			verify(slotPort, never()).save(any());
		}
	}

	@Nested
	@DisplayName("Slot Overlap Tests")
	class SlotOverlapTests {

		@Test
		@DisplayName("Should throw SlotOverlapException when slot overlaps with existing slot")
		void shouldThrowExceptionWhenSlotOverlaps() {
			Slot existingSlot = new Slot();
			existingSlot.setId(2L);

			when(userPort.existsById(1L)).thenReturn(true);
			when(slotPort.findOverlappingSlots(anyLong(), any(), any())).thenReturn(List.of(existingSlot));

			assertThrows(SlotOverlapException.class, () -> createSlotUseCase.createSlot(validSlot));
			verify(slotPort, never()).save(any());
		}
	}
}
