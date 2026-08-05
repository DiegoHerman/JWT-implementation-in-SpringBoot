package com.diegojr.practice.spring_demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.diegojr.practice.spring_demo.models.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long>{

}
