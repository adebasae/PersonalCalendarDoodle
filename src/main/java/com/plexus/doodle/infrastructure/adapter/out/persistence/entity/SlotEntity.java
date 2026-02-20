package com.plexus.doodle.infrastructure.adapter.out.persistence.entity;

import com.plexus.doodle.domain.model.SlotStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "slots", indexes = {@Index(name = "idx_user_id", columnList = "user_id"),
		@Index(name = "idx_status", columnList = "status"), @Index(name = "idx_start_time", columnList = "start_time"),
		@Index(name = "idx_end_time", columnList = "end_time"),
		@Index(name = "idx_user_status_time", columnList = "user_id,status,start_time,end_time")})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SlotEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false)
	private UserEntity user;
	@Column(name = "start_time", nullable = false)
	private LocalDateTime startTime;
	@Column(name = "end_time", nullable = false)
	private LocalDateTime endTime;
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	@Builder.Default
	private SlotStatus status = SlotStatus.FREE;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "meeting_id")
	private MeetingEntity meeting;
	@Column(name = "created_at", nullable = false, updatable = false)
	private LocalDateTime createdAt;
	@Column(name = "updated_at")
	private LocalDateTime updatedAt;
	@PrePersist
	void onCreate() {
		final LocalDateTime now = LocalDateTime.now();
		if (this.createdAt == null) {
			this.createdAt = now;
		}
		this.updatedAt = now;
	}
	@PreUpdate
	void onUpdate() {
		this.updatedAt = LocalDateTime.now();
	}
}
