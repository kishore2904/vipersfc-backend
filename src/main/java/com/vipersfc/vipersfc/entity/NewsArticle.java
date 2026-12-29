package com.vipersfc.vipersfc.entity;

import java.time.OffsetDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "news_articles")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class NewsArticle extends BaseEntity {

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "author_id")
	private AdminUser author;

	@Column(nullable = false, length = 255)
	private String title;

	@Column(nullable = false, unique = true, length = 280)
	private String slug;

	@Column(columnDefinition = "text")
	private String summary;

	@Column(nullable = false, columnDefinition = "text")
	private String content;

	@Column(name = "cover_image_url", columnDefinition = "text")
	private String coverImageUrl;

	@Column(name = "cover_image_public_id", length = 255)
	private String coverImagePublicId;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private Status status = Status.DRAFT;

	@Column(name = "published_at")
	private OffsetDateTime publishedAt;

	public enum Status {
		DRAFT,
		PUBLISHED,
		ARCHIVED
	}
}

