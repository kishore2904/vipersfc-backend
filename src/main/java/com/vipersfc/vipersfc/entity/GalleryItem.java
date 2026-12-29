package com.vipersfc.vipersfc.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "gallery_items")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class GalleryItem extends BaseEntity {

	@Column(length = 255)
	private String title;

	@Column(columnDefinition = "text")
	private String description;

	@Enumerated(EnumType.STRING)
	@Column(name = "media_type", nullable = false, length = 20)
	private MediaType mediaType;

	@Column(name = "media_url", nullable = false, columnDefinition = "text")
	private String mediaUrl;

	@Column(name = "media_public_id", length = 255)
	private String mediaPublicId;

	@Column(name = "thumbnail_url", columnDefinition = "text")
	private String thumbnailUrl;

	@Column(name = "display_order", nullable = false)
	private int displayOrder;

	@Column(name = "is_featured", nullable = false)
	private boolean featured;

	@Column(name = "is_active", nullable = false)
	private boolean active = true;

	public enum MediaType {
		IMAGE,
		VIDEO
	}
}

