package com.plexus.doodle.application.service.slot;

import com.plexus.doodle.domain.exception.UserNotFoundException;
import com.plexus.doodle.domain.model.Slot;
import com.plexus.doodle.domain.model.SlotStatus;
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

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("GetFreeSlotsByTimeFrameUseCase Tests")
class GetFreeSlotsByTimeFrameUseCaseImplTest {

	@Mock
	private SlotPort slotPort;

	@Mock
	private UserPort userPort;

	@InjectMocks
	private GetFreeSlotsByTimeFrameUseCaseImpl getFreeSlotsByTimeFrameUseCase;

	private Slot freeSlot;
	private LocalDateTime startTime;
	private LocalDateTime endTime;

	@BeforeEach
	void setUp() {
		startTime = LocalDateTime.now().plusHours(1);
		endTime = LocalDateTime.now().plusHours(10);
		TimeRange timeRange = new TimeRange(startTime, startTime.plusHours(1));

		freeSlot = UtilTest.buildDefaultSlot();
		freeSlot.setTimeRangeVo(timeRange);
	}

	@Nested
	@DisplayName("Successful Retrieval Tests")
	class SuccessfulRetrievalTests {

		@Test
		@DisplayName("Should return free slots when user exists")
		void shouldReturnFreeSlotsWhenUserExists() {
			when(userPort.existsById(1L)).thenReturn(true);
			when(slotPort.findByUserIdAndStatusAndTimeRange(eq(1L), eq(SlotStatus.FREE), any(), any()))
					.thenReturn(List.of(freeSlot));

			List<Slot> result = getFreeSlotsByTimeFrameUseCase.getFreeSlots(1L, startTime, endTime);

			assertNotNull(result);
			assertEquals(1, result.size());
			assertEquals(SlotStatus.FREE, result.get(0).getStatus());
			verify(userPort).existsById(1L);
			verify(slotPort).findByUserIdAndStatusAndTimeRange(eq(1L), eq(SlotStatus.FREE), any(), any());
		}

		@Test
		@DisplayName("Should return empty list when no free slots exist")
		void shouldReturnEmptyListWhenNoFreeSlotsExist() {
			when(userPort.existsById(1L)).thenReturn(true);
			when(slotPort.findByUserIdAndStatusAndTimeRange(eq(1L), eq(SlotStatus.FREE), any(), any()))
					.thenReturn(Collections.emptyList());

			List<Slot> result = getFreeSlotsByTimeFrameUseCase.getFreeSlots(1L, startTime, endTime);

			assertNotNull(result);
			assertTrue(result.isEmpty());
			verify(userPort).existsById(1L);
		}
	}

	@Nested
	@DisplayName("User Not Found Tests")
	class UserNotFoundTests {

		@Test
		@DisplayName("Should throw UserNotFoundException when user does not exist")
		void shouldThrowExceptionWhenUserDoesNotExist() {
			when(userPort.existsById(999L)).thenReturn(false);

			assertThrows(UserNotFoundException.class,
					() -> getFreeSlotsByTimeFrameUseCase.getFreeSlots(999L, startTime, endTime));
			verify(slotPort, never()).findByUserIdAndStatusAndTimeRange(anyLong(), any(), any(), any());
		}
	}
}
