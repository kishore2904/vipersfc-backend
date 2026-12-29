package com.vipersfc.vipersfc.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "players")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Player extends BaseEntity {

	@Column(name = "full_name", nullable = false, length = 150)
	private String fullName;

	@Column(name = "jersey_number", unique = true)
	private Integer jerseyNumber;

	@Column(nullable = false, length = 30)
	private String position;

	@Column(columnDefinition = "text")
	private String bio;

	@Column(name = "image_url", columnDefinition = "text")
	private String imageUrl;

	@Column(name = "image_public_id", length = 255)
	private String imagePublicId;

	@Column(name = "is_captain", nullable = false)
	private boolean captain;

	@Column(name = "is_active", nullable = false)
	private boolean active = true;

	@Column(name = "display_order", nullable = false)
	private int displayOrder;
}

