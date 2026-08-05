package com.diegojr.practice.spring_demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.diegojr.practice.spring_demo.models.OauthAccount;

public interface OauthRepository extends JpaRepository<OauthAccount,Long>{

	@Query("SELECT o FROM OauthAccount o WHERE o.providerId=:providerId")
	OauthAccount findByProviderId(@Param("providerId") String providerId);
}
