package com.diegojr.practice.spring_demo.models;


import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="refresh_tokens")
public class RefreshToken {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name="user_id")
	private User user;
	
	@Column(name="refreshtoken")
	private String refreshToken;
	
	@Column(name="oldrefreshtoken")
	private String oldRefreshToken;
	
	@Column(name="issued_at")
	private Instant issuedAt=Instant.now();
	
	@Column(name="expires_at")
	private Instant expiresAt=Instant.now().plusMillis(7*60*1000);
	
	@Enumerated(EnumType.STRING)
	@Column(name="status",insertable=false)
	private RefreshTokenStatus status=RefreshTokenStatus.ACTIVE;
	
	public RefreshToken() {}
	
	public RefreshToken(String refreshToken, User user, String oldRefreshToken) {
		this.refreshToken=refreshToken;
		this.user=user;
		this.oldRefreshToken=oldRefreshToken;
	}
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getRefreshToken() {
		return refreshToken;
	}

	public void setRefreshToken(String refreshToken) {
		this.refreshToken = refreshToken;
	}

	public String getOldRefreshToken() {
		return oldRefreshToken;
	}

	public void setOldRefreshToken(String oldRefreshToken) {
		this.oldRefreshToken = oldRefreshToken;
	}


	public RefreshTokenStatus getStatus() {
		return status;
	}

	public void setStatus(RefreshTokenStatus status) {
		this.status = status;
	}
	
	public boolean isExpired() {
		return Instant.now().isAfter(expiresAt);
	}
	
}
