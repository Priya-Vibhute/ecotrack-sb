package com.learn.ecotrack.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.ecotrack.entities.WorkShop;

public interface WorkShopRepository extends JpaRepository<WorkShop,Integer> {

}
