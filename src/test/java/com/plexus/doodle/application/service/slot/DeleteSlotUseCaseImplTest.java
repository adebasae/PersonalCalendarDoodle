package com.plexus.doodle.application.service.slot;

import com.plexus.doodle.domain.exception.SlotNotFoundException;
import com.plexus.doodle.domain.ports.out.slot.SlotPort;
import com.plexus.doodle.utilTest.UtilTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static com.plexus.doodle.utilTest.UtilTest.ID_NOT_FOUND;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("DeleteSlotUseCase Tests")
class DeleteSlotUseCaseImplTest {

	@Mock
	private SlotPort slotPort;

	@InjectMocks
	private DeleteSlotUseCaseImpl deleteSlotUseCase;

	@Nested
	@DisplayName("Successful Deletion Tests")
	class SuccessfulDeletionTests {

		@Test
		@DisplayName("Should delete slot when slot exists")
		void shouldDeleteSlotWhenSlotExists() {
			when(slotPort.existsById(UtilTest.ID_EXIST_DEFAULT)).thenReturn(true);
			doNothing().when(slotPort).deleteById(1L);

			assertDoesNotThrow(() -> deleteSlotUseCase.deleteSlot(UtilTest.ID_EXIST_DEFAULT));
			verify(slotPort).existsById(UtilTest.ID_EXIST_DEFAULT);
			verify(slotPort).deleteById(UtilTest.ID_EXIST_DEFAULT);
		}
	}

	@Nested
	@DisplayName("Slot Not Found Tests")
	class SlotNotFoundTests {

		@Test
		@DisplayName("Should throw SlotNotFoundException when slot does not exist")
		void shouldThrowExceptionWhenSlotDoesNotExist() {
			when(slotPort.existsById(ID_NOT_FOUND)).thenReturn(false);

			assertThrows(SlotNotFoundException.class, () -> deleteSlotUseCase.deleteSlot(ID_NOT_FOUND));
			verify(slotPort).existsById(ID_NOT_FOUND);
			verify(slotPort, never()).deleteById(anyLong());
		}
	}
}
