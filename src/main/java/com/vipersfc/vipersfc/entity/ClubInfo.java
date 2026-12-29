package com.vipersfc.vipersfc.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "club_info")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ClubInfo extends BaseEntity {

	@Column(name = "club_name", nullable = false, length = 150)
	private String clubName;

	@Column(name = "short_name", length = 50)
	private String shortName;

	@Column(length = 255)
	private String motto;

	@Column(name = "established_year")
	private Integer establishedYear;

	@Column(columnDefinition = "text")
	private String description;

	@Column(name = "logo_url", columnDefinition = "text")
	private String logoUrl;

	@Column(name = "logo_public_id", length = 255)
	private String logoPublicId;

	@Column(length = 255)
	private String email;

	@Column(length = 30)
	private String phone;

	@Column(columnDefinition = "text")
	private String address;

	@Column(name = "instagram_url", columnDefinition = "text")
	private String instagramUrl;

	@Column(name = "youtube_url", columnDefinition = "text")
	private String youtubeUrl;
}

