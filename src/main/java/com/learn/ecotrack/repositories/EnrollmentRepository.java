package com.learn.ecotrack.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.ecotrack.entities.Enrollments;

public interface EnrollmentRepository extends JpaRepository<Enrollments, Integer>{

	
	boolean existsByUserIdAndWorkShopId(String userId,int workShopId);
	long countByWorkShopId(int id);
	Optional<Enrollments> findByRazorpayOrderId(String razorpayOrderId);


}
