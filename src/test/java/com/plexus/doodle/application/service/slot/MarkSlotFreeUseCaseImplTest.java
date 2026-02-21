package com.plexus.doodle.application.service.slot;

import com.plexus.doodle.domain.exception.SlotNotFoundException;
import com.plexus.doodle.domain.model.Slot;
import com.plexus.doodle.domain.model.SlotStatus;
import com.plexus.doodle.domain.ports.out.slot.SlotPort;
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
import static com.plexus.doodle.utilTest.UtilTest.ID_NOT_FOUND;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("MarkSlotFreeUseCase Tests")
class MarkSlotFreeUseCaseImplTest {

	@Mock
	private SlotPort slotPort;

	@InjectMocks
	private MarkSlotFreeUseCaseImpl markSlotFreeUseCase;

	private Slot busySlot;

	@BeforeEach
	void setUp() {
		busySlot = UtilTest.buildDefaultSlot();
		busySlot.setEventId(100L);
	}

	@Nested
	@DisplayName("Successful Mark Free Tests")
	class SuccessfulMarkFreeTests {

		@Test
		@DisplayName("Should mark slot as free when slot exists")
		void shouldMarkSlotAsFreeWhenSlotExists() {
			when(slotPort.findById(ID_EXIST_DEFAULT)).thenReturn(Optional.of(busySlot));
			when(slotPort.save(any(Slot.class))).thenAnswer(invocation -> invocation.getArgument(0));

			Slot result = markSlotFreeUseCase.markSlotAsFree(ID_EXIST_DEFAULT);

			assertNotNull(result);
			assertEquals(SlotStatus.FREE, result.getStatus());
			assertNull(result.getEventId());
			assertNotNull(result.getUpdatedAt());
			verify(slotPort).findById(ID_EXIST_DEFAULT);
			verify(slotPort).save(busySlot);
		}
	}

	@Nested
	@DisplayName("Slot Not Found Tests")
	class SlotNotFoundTests {

		@Test
		@DisplayName("Should throw SlotNotFoundException when slot does not exist")
		void shouldThrowExceptionWhenSlotDoesNotExist() {
			when(slotPort.findById(ID_NOT_FOUND)).thenReturn(Optional.empty());

			assertThrows(SlotNotFoundException.class, () -> markSlotFreeUseCase.markSlotAsFree(ID_NOT_FOUND));
			verify(slotPort, never()).save(any());
		}
	}
}
