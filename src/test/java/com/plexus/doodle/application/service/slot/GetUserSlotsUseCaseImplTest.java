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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;

import static com.plexus.doodle.utilTest.UtilTest.ID_EXIST_DEFAULT;
import static com.plexus.doodle.utilTest.UtilTest.ID_NOT_FOUND;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("GetUserSlotsUseCase Tests")
class GetUserSlotsUseCaseImplTest {

	@Mock
	private SlotPort slotPort;

	@Mock
	private UserPort userPort;

	@InjectMocks
	private GetUserSlotsUseCaseImpl getUserSlotsUseCase;

	private Slot slot1;
	private Slot slot2;
	private Pageable pageable;

	@BeforeEach
	void setUp() {
		LocalDateTime startTime = LocalDateTime.now().plusHours(1);
		LocalDateTime endTime = LocalDateTime.now().plusHours(2);
		TimeRange timeRange = new TimeRange(startTime, endTime);

		slot1 = UtilTest.buildDefaultSlot();
		slot1.setTimeRangeVo(timeRange);

		slot2 = new Slot();
		slot2.setId(2L);
		slot2.setUserId(ID_EXIST_DEFAULT);
		slot2.setTimeRangeVo(new TimeRange(startTime.plusHours(2), endTime.plusHours(2)));
		slot2.setStatus(SlotStatus.BUSY);

		pageable = PageRequest.of(0, 10);
	}

	@Nested
	@DisplayName("Successful Retrieval Tests")
	class SuccessfulRetrievalTests {

		@Test
		@DisplayName("Should return user slots when user exists")
		void shouldReturnUserSlotsWhenUserExists() {
			Page<Slot> slotsPage = new PageImpl<>(List.of(slot1, slot2));

			when(userPort.existsById(ID_EXIST_DEFAULT)).thenReturn(true);
			when(slotPort.findByUsuarioId(ID_EXIST_DEFAULT, pageable)).thenReturn(slotsPage);

			Page<Slot> result = getUserSlotsUseCase.getUserSlots(ID_EXIST_DEFAULT, pageable);

			assertNotNull(result);
			assertEquals(2, result.getContent().size());
			verify(userPort).existsById(ID_EXIST_DEFAULT);
			verify(slotPort).findByUsuarioId(ID_EXIST_DEFAULT, pageable);
		}

		@Test
		@DisplayName("Should return empty page when user has no slots")
		void shouldReturnEmptyPageWhenUserHasNoSlots() {
			Page<Slot> emptyPage = Page.empty();

			when(userPort.existsById(ID_EXIST_DEFAULT)).thenReturn(true);
			when(slotPort.findByUsuarioId(ID_EXIST_DEFAULT, pageable)).thenReturn(emptyPage);

			Page<Slot> result = getUserSlotsUseCase.getUserSlots(ID_EXIST_DEFAULT, pageable);

			assertNotNull(result);
			assertTrue(result.isEmpty());
			verify(userPort).existsById(ID_EXIST_DEFAULT);
			verify(slotPort).findByUsuarioId(ID_EXIST_DEFAULT, pageable);
		}
	}

	@Nested
	@DisplayName("User Not Found Tests")
	class UserNotFoundTests {

		@Test
		@DisplayName("Should throw UserNotFoundException when user does not exist")
		void shouldThrowExceptionWhenUserDoesNotExist() {
			when(userPort.existsById(ID_NOT_FOUND)).thenReturn(false);

			assertThrows(UserNotFoundException.class, () -> getUserSlotsUseCase.getUserSlots(ID_NOT_FOUND, pageable));
			verify(slotPort, never()).findByUsuarioId(anyLong(), any());
		}
	}
}
