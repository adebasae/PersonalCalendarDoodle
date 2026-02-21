package com.plexus.doodle.utilTest;

import com.plexus.doodle.domain.model.Meeting;
import com.plexus.doodle.domain.model.Slot;
import com.plexus.doodle.domain.model.SlotStatus;
import com.plexus.doodle.domain.model.vo.TimeRange;

import java.time.LocalDateTime;

public final class UtilTest {

	public static final long ID_EXIST_DEFAULT = 1L;
	public static final long ID_NOT_FOUND = 999L;
	public static final String TEST_MEETING = "Test Meeting";

	public static Meeting buildDefaultMeeting() {
		Meeting existingMeeting = new Meeting();
		existingMeeting.setId(ID_EXIST_DEFAULT);
		existingMeeting.setTitle(TEST_MEETING);
		existingMeeting.setUserCount(5);
		return existingMeeting;
	}

	public static Slot buildDefaultSlot() {

		Slot freeSlot = new Slot();
		freeSlot.setId(ID_EXIST_DEFAULT);
		freeSlot.setUserId(ID_EXIST_DEFAULT);
		freeSlot.setStatus(SlotStatus.FREE);
		freeSlot.setTimeRangeVo(new TimeRange(LocalDateTime.now().plusHours(1), LocalDateTime.now().plusHours(2)));
		return freeSlot;
	}
}
