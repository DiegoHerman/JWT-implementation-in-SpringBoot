package com.diegojr.practice.spring_demo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.diegojr.practice.spring_demo.models.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
	
	@Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%',:keyword,'%'))")
	List<Product> searchProductsByKeyword(@Param("keyword") String keyword);
}
