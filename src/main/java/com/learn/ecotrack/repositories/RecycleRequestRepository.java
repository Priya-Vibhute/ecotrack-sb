package com.learn.ecotrack.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.ecotrack.entities.RecycleRequest;

public interface RecycleRequestRepository  extends JpaRepository<RecycleRequest, Integer>{
	
	List<RecycleRequest> findByUserId(String userId);

}
