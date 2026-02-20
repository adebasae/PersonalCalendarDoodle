package com.plexus.doodle.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "meetings", indexes = {@Index(name = "idx_title", columnList = "title")})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeetingEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false, unique = true)
	private String title;
	@Column(length = 1000)
	private String description;
	@Column(name = "user_count", nullable = false)
	private Integer userCount;
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "meeting")
	@Builder.Default
	private List<SlotEntity> slots = new ArrayList<>();
	@Column(name = "created_at", nullable = false)
	private LocalDateTime createdAt;
}
