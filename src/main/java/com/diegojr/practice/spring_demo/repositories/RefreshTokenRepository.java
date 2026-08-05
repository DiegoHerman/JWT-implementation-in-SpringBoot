package com.diegojr.practice.spring_demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.diegojr.practice.spring_demo.models.RefreshToken;
import com.diegojr.practice.spring_demo.models.User;

import jakarta.transaction.Transactional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken,Long> {

	@Query("SELECT t FROM RefreshToken t WHERE t.refreshToken=:refreshToken")
	RefreshToken findByToken(@Param("refreshToken")String refreshToken);
	
	@Transactional
	@Modifying
	@Query("DELETE FROM RefreshToken t WHERE t.user=:user")
	void revokeAllUserTokens(@Param("user") User user);
}
