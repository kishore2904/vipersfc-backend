package com.vipersfc.vipersfc.entity;

import java.time.OffsetDateTime;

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
@Table(name = "matches")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ClubMatch extends BaseEntity {

	@Column(nullable = false, length = 150)
	private String opponent;

	@Column(length = 150)
	private String competition;

	@Column(length = 255)
	private String venue;

	@Column(name = "match_date", nullable = false)
	private OffsetDateTime matchDate;

	@Enumerated(EnumType.STRING)
	@Column(name = "match_type", nullable = false, length = 20)
	private MatchType matchType = MatchType.HOME;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private Status status = Status.UPCOMING;

	@Column(name = "home_score")
	private Integer homeScore;

	@Column(name = "away_score")
	private Integer awayScore;

	@Column(name = "match_report", columnDefinition = "text")
	private String matchReport;

	@Column(name = "opponent_logo_url", columnDefinition = "text")
	private String opponentLogoUrl;

	public enum MatchType {
		HOME,
		AWAY,
		NEUTRAL
	}

	public enum Status {
		UPCOMING,
		LIVE,
		COMPLETED,
		CANCELLED
	}
}

