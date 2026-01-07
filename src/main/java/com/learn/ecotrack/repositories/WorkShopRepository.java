package com.learn.ecotrack.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.ecotrack.entities.WorkShop;
import com.learn.ecotrack.projections.EnrollmentProjection;

public interface WorkShopRepository extends JpaRepository<WorkShop,Integer> {
	
	 List<EnrollmentProjection> findAllBy();

}
